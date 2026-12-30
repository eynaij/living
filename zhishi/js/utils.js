export const $ = (sel, root = document) => root.querySelector(sel);
export const $$ = (sel, root = document) => [...root.querySelectorAll(sel)];

export const uid = (prefix = "id") =>
  `${prefix}_${Date.now().toString(36)}${Math.random().toString(36).slice(2, 7)}`;

export const pad2 = (n) => String(n).padStart(2, "0");

export const clamp = (n, min, max) => Math.min(max, Math.max(min, n));

export const sum = (arr, fn = (x) => x) => arr.reduce((s, x) => s + fn(x), 0);

export function escapeHtml(value) {
  return String(value ?? "")
    .replaceAll("&", "&amp;")
    .replaceAll("<", "&lt;")
    .replaceAll(">", "&gt;")
    .replaceAll('"', "&quot;")
    .replaceAll("'", "&#039;");
}

export const icon = (name, cls = "") =>
  `<svg class="icon ${cls}" aria-hidden="true"><use href="#i-${name}"></use></svg>`;

/* ------------------------------ dates ------------------------------ */
export const startOfDay = (d) => new Date(d.getFullYear(), d.getMonth(), d.getDate());
export const addDays = (d, n) => new Date(d.getFullYear(), d.getMonth(), d.getDate() + n);
export const addMinutes = (d, n) => new Date(d.getTime() + n * 60000);
export const dayKey = (d) =>
  `${d.getFullYear()}-${pad2(d.getMonth() + 1)}-${pad2(d.getDate())}`;
export function parseDayKey(key) {
  const [y, m, d] = key.split("-").map(Number);
  return new Date(y, m - 1, d);
}
export const sameDay = (a, b) => dayKey(a) === dayKey(b);
export const isToday = (d) => sameDay(d, new Date());
export function startOfWeek(date, weekStart = 1) {
  const d = startOfDay(date);
  const diff = (d.getDay() - weekStart + 7) % 7;
  return addDays(d, -diff);
}
export function dayRange(date, startHour = 0) {
  const start = new Date(date.getFullYear(), date.getMonth(), date.getDate(), startHour, 0, 0, 0);
  return { start, end: addDays(start, 1) };
}
export const weekdayCN = ["日", "一", "二", "三", "四", "五", "六"];
export const weekdayEN = ["S", "M", "T", "W", "T", "F", "S"];

export function formatDateCN(date, withYear = false) {
  const base = `${date.getMonth() + 1}月${date.getDate()}日`;
  return withYear ? `${date.getFullYear()}年${base}` : base;
}
export function formatDateShort(date) {
  return `${date.getMonth() + 1}/${date.getDate()}`;
}
export const formatTime = (d) => `${pad2(d.getHours())}:${pad2(d.getMinutes())}`;
export function formatTimeInput(d) {
  return formatTime(d);
}
export function formatDateInput(d) {
  return dayKey(d);
}
export function parseDateTime(dayStr, timeStr) {
  const d = parseDayKey(dayStr);
  const [h, m] = String(timeStr || "00:00").split(":").map(Number);
  return new Date(d.getFullYear(), d.getMonth(), d.getDate(), h || 0, m || 0, 0, 0);
}
export function minutesOfDay(d) {
  return d.getHours() * 60 + d.getMinutes() + d.getSeconds() / 60;
}
export function minutesToClock(min) {
  const m = ((Math.round(min) % 1440) + 1440) % 1440;
  return `${pad2(Math.floor(m / 60))}:${pad2(m % 60)}`;
}
export function relativeDayLabel(date) {
  const today = startOfDay(new Date());
  const diff = Math.round((startOfDay(date) - today) / 86400000);
  if (diff === 0) return "今天";
  if (diff === 1) return "明天";
  if (diff === -1) return "昨天";
  if (diff > 1 && diff < 7) return `${diff} 天后`;
  if (diff < -1 && diff > -7) return `${Math.abs(diff)} 天前`;
  return formatDateCN(date);
}
export function dateAtMinutes(day, minutes) {
  const base = startOfDay(day);
  return addMinutes(base, minutes);
}

/* ---------------------------- durations ---------------------------- */
export function minutesBetween(start, end) {
  return Math.max(0, Math.round((end.getTime() - start.getTime()) / 60000));
}
export function fmtDuration(totalMinutes, opts = {}) {
  const m = Math.max(0, Math.round(totalMinutes));
  if (m < 1) return opts.zero ?? "0m";
  const h = Math.floor(m / 60);
  const mm = m % 60;
  if (opts.compact) {
    if (h === 0) return `${mm}m`;
    if (mm === 0) return `${h}h`;
    return `${h}h`;
  }
  if (h === 0) return `${mm}m`;
  if (mm === 0) return `${h}h`;
  return `${h}h ${mm}m`;
}
export function fmtDurationShort(totalMinutes) {
  const m = Math.max(0, Math.round(totalMinutes));
  const h = Math.floor(m / 60);
  const mm = m % 60;
  if (h === 0) return `${mm}m`;
  return `${h}:${pad2(mm)}`;
}
export function fmtSeconds(totalSeconds) {
  const s = Math.max(0, Math.floor(totalSeconds));
  const h = Math.floor(s / 3600);
  const m = Math.floor((s % 3600) / 60);
  const sec = s % 60;
  return h > 0 ? `${h}:${pad2(m)}:${pad2(sec)}` : `${pad2(m)}:${pad2(sec)}`;
}

/* ---------------------------- records ---------------------------- */
export function recordEnd(record, now = new Date()) {
  return record.end ? new Date(record.end) : now;
}
export function recordMinutes(record, now = new Date()) {
  return minutesBetween(new Date(record.start), recordEnd(record, now));
}
export function clippedMinutes(record, rangeStart, rangeEnd, now = new Date()) {
  const start = new Date(record.start);
  const end = recordEnd(record, now);
  const s = Math.max(start.getTime(), rangeStart.getTime());
  const e = Math.min(end.getTime(), rangeEnd.getTime());
  return Math.max(0, Math.round((e - s) / 60000));
}
export function rangeRecords(records, rangeStart, rangeEnd, now = new Date()) {
  return records.filter((r) => {
    const start = new Date(r.start);
    const end = recordEnd(r, now);
    return start < rangeEnd && end > rangeStart;
  });
}

/* ---------------------------- misc ---------------------------- */
export function groupBy(arr, fn) {
  const map = new Map();
  for (const item of arr) {
    const key = fn(item);
    if (!map.has(key)) map.set(key, []);
    map.get(key).push(item);
  }
  return map;
}
export const percent = (value, total) => (total > 0 ? (value / total) * 100 : 0);

export function downloadJSON(filename, data) {
  const text = JSON.stringify(data, null, 2);
  if (window.ZhishiAndroid && window.ZhishiAndroid.exportJSON) {
    try {
      window.ZhishiAndroid.exportJSON(filename, text);
      return;
    } catch (err) {
      console.warn("native export failed", err);
    }
  }
  const blob = new Blob([text], { type: "application/json" });
  const url = URL.createObjectURL(blob);
  const a = document.createElement("a");
  a.href = url;
  a.download = filename;
  document.body.appendChild(a);
  a.click();
  a.remove();
  setTimeout(() => URL.revokeObjectURL(url), 1000);
}

export function readFileAsText(file) {
  return new Promise((resolve, reject) => {
    const reader = new FileReader();
    reader.onload = () => resolve(String(reader.result));
    reader.onerror = reject;
    reader.readAsText(file);
  });
}

export function debounce(fn, wait = 200) {
  let t;
  return (...args) => {
    clearTimeout(t);
    t = setTimeout(() => fn(...args), wait);
  };
}

export function formatDateRange(start, end) {
  if (sameDay(start, addDays(end, -1))) {
    return formatDateCN(start, start.getFullYear() !== new Date().getFullYear());
  }
  return `${formatDateCN(start)} – ${formatDateCN(end)}`;
}

export function pluralRecords(n) {
  return `${n} 条记录`;
}
