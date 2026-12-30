import {
  addDays,
  clippedMinutes,
  dayRange,
  minutesBetween,
  rangeRecords,
  recordEnd,
  startOfDay,
  dayKey,
} from "./utils.js";

const FALLBACK_CATEGORY = { id: "cat_unknown", name: "未分类", color: "#8b8b95" };

export function getCategory(state, id) {
  return state.categories.find((c) => c.id === id) || FALLBACK_CATEGORY;
}

export function getPlan(state, id) {
  return state.plans.find((p) => p.id === id) || null;
}

export function categoryMap(state) {
  return new Map(state.categories.map((c) => [c.id, c]));
}

export function planMap(state) {
  return new Map(state.plans.map((p) => [p.id, p]));
}

export function runningRecord(state) {
  return state.records.find((r) => !r.end) || null;
}

export function planChildren(state, planId) {
  return state.plans.filter((p) => p.parentId === planId);
}

export function descendantPlanIds(state, planId) {
  const ids = new Set([planId]);
  let changed = true;
  while (changed) {
    changed = false;
    for (const p of state.plans) {
      if (p.parentId && ids.has(p.parentId) && !ids.has(p.id)) {
        ids.add(p.id);
        changed = true;
      }
      if (!p.parentId && p.id === planId) ids.add(p.id);
    }
  }
  return ids;
}

export function planDirectMinutes(state, planId, now = new Date()) {
  let minutes = 0;
  for (const r of state.records) {
    if (r.planId === planId) {
      minutes += minutesBetween(new Date(r.start), recordEnd(r, now));
    }
  }
  for (const t of state.todos) {
    if (t.done && t.planId === planId) minutes += t.estimateMin || 0;
  }
  return minutes;
}

export function planProgress(state, plan, now = new Date(), cache = new Map()) {
  if (!plan) return 0;
  if (cache.has(plan.id)) return cache.get(plan.id);
  const children = planChildren(state, plan.id);
  let value;
  if (children.length) {
    const totalWeight = children.reduce((s, c) => s + (c.weight || 1), 0) || 1;
    value =
      children.reduce((s, c) => s + planProgress(state, c, now, cache) * (c.weight || 1), 0) /
      totalWeight;
  } else if (plan.targetMin) {
    value = (planDirectMinutes(state, plan.id, now) / plan.targetMin) * 100;
  } else {
    value = plan.manualProgress || 0;
  }
  value = Math.max(0, Math.min(100, Math.round(value)));
  cache.set(plan.id, value);
  return value;
}

export function rootPlans(state) {
  return state.plans.filter((p) => !p.parentId);
}

export function overallProgress(state, now = new Date()) {
  const roots = rootPlans(state);
  if (!roots.length) return 0;
  const cache = new Map();
  const total = roots.reduce((s, p) => s + (p.weight || 1), 0) || 1;
  return Math.round(
    roots.reduce((s, p) => s + planProgress(state, p, now, cache) * (p.weight || 1), 0) / total
  );
}

export function planMinutesInRange(state, planId, rangeStart, rangeEnd, now = new Date()) {
  const ids = descendantPlanIds(state, planId);
  return state.records.reduce((sum, r) => {
    if (!ids.has(r.planId)) return sum;
    return sum + clippedMinutes(r, rangeStart, rangeEnd, now);
  }, 0);
}

export function planDailyMinutes(state, planId, days = 7, anchor = new Date()) {
  const ids = descendantPlanIds(state, planId);
  const anchorDay = startOfDay(anchor);
  const result = [];
  for (let i = days - 1; i >= 0; i -= 1) {
    const d = addDays(anchorDay, -i);
    const { start, end } = dayRange(d, 0);
    const minutes = state.records.reduce((sum, r) => {
      if (!ids.has(r.planId)) return sum;
      return sum + clippedMinutes(r, start, end, new Date());
    }, 0);
    result.push({ date: d, minutes });
  }
  return result;
}

export function recordsForDay(state, date, dayStart = 0, now = new Date()) {
  const { start, end } = dayRange(date, dayStart);
  return rangeRecords(state.records, start, end, now)
    .filter((r) => new Date(r.start) < end && recordEnd(r, now) > start)
    .sort((a, b) => new Date(a.start) - new Date(b.start));
}

export function dayTotalMinutes(state, date, dayStart = 0, now = new Date()) {
  const { start, end } = dayRange(date, dayStart);
  return state.records.reduce((s, r) => s + clippedMinutes(r, start, end, now), 0);
}

export function rangeTotalMinutes(state, start, end, now = new Date()) {
  return state.records.reduce((s, r) => s + clippedMinutes(r, start, end, now), 0);
}

export function categoryStats(state, start, end, now = new Date()) {
  const map = new Map();
  for (const r of state.records) {
    const minutes = clippedMinutes(r, start, end, now);
    if (minutes <= 0) continue;
    if (!map.has(r.categoryId)) map.set(r.categoryId, { minutes: 0, count: 0 });
    const entry = map.get(r.categoryId);
    entry.minutes += minutes;
    entry.count += 1;
  }
  return [...map.entries()]
    .map(([categoryId, v]) => ({
      category: getCategory(state, categoryId),
      minutes: v.minutes,
      count: v.count,
    }))
    .sort((a, b) => b.minutes - a.minutes);
}

export function trendDays(state, endDate, days = 7, now = new Date()) {
  const anchor = startOfDay(endDate);
  const out = [];
  for (let i = days - 1; i >= 0; i -= 1) {
    const d = addDays(anchor, -i);
    const { start, end } = dayRange(d, 0);
    out.push({
      date: d,
      minutes: rangeTotalMinutes(state, start, end, now),
      byCategory: categoryStats(state, start, end, now),
    });
  }
  return out;
}

export function todoStats(state) {
  const total = state.todos.length;
  const done = state.todos.filter((t) => t.done).length;
  return { total, done, open: total - done, progress: total ? done / total : 0 };
}

export function todosForQuadrant(state, quadrant) {
  return state.todos.filter((t) => t.quadrant === quadrant);
}

export function activeTodosCount(state) {
  return state.todos.filter((t) => !t.done).length;
}

export function categoryUsage(state) {
  const counts = new Map();
  for (const r of state.records) counts.set(r.categoryId, (counts.get(r.categoryId) || 0) + 1);
  return counts;
}

export function todayKey() {
  return dayKey(new Date());
}
