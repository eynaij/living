import { store } from "../store.js";
import { dayTotalMinutes, getCategory, recordsForDay } from "../selectors.js";
import {
  addDays,
  dayKey,
  escapeHtml,
  fmtDuration,
  fmtSeconds,
  formatTime,
  icon,
  minutesBetween,
  parseDayKey,
  recordEnd,
  relativeDayLabel,
  startOfWeek,
  weekdayCN,
  isToday,
  formatDateCN,
} from "../utils.js";

function filterRecords(state, records, ui, now) {
  const hidden = new Set(ui.hiddenCategories || []);
  return records.filter((r) => {
    if (hidden.has(r.categoryId)) return false;
    if (r.end === null) return true;
    if (ui.hideShort && minutesBetween(new Date(r.start), recordEnd(r, now)) < 5) return false;
    return true;
  });
}

function clusterRecords(records, now) {
  const sorted = [...records].sort((a, b) => new Date(a.start) - new Date(b.start));
  const clusters = [];
  for (const rec of sorted) {
    const start = new Date(rec.start);
    const end = recordEnd(rec, now);
    const last = clusters[clusters.length - 1];
    if (!last || start >= last.end) {
      clusters.push({ items: [rec], start, end });
    } else {
      last.items.push(rec);
      if (end > last.end) last.end = end;
    }
  }
  return clusters;
}

function layoutDay(records, now) {
  const sorted = [...records].sort((a, b) => new Date(a.start) - new Date(b.start));
  const clusters = [];
  for (const rec of sorted) {
    const start = new Date(rec.start);
    const end = recordEnd(rec, now);
    const last = clusters[clusters.length - 1];
    if (!last || start >= last.end) {
      clusters.push({ items: [rec], end });
    } else {
      last.items.push(rec);
      if (end > last.end) last.end = end;
    }
  }
  for (const cluster of clusters) {
    const colEnds = [];
    for (const rec of cluster.items) {
      const start = new Date(rec.start);
      const end = recordEnd(rec, now);
      let col = colEnds.findIndex((t) => t <= start);
      if (col === -1) {
        col = colEnds.length;
        colEnds.push(end);
      } else {
        colEnds[col] = end;
      }
      rec._col = col;
    }
    for (const rec of cluster.items) rec._cols = Math.max(1, colEnds.length);
  }
  return records;
}

function renderRecordCard(state, rec, now) {
  const cat = getCategory(state, rec.categoryId);
  const plan = rec.planId ? state.plans.find((p) => p.id === rec.planId) : null;
  const running = !rec.end;
  const seconds = Math.max(1, Math.floor((now - new Date(rec.start)) / 1000));
  const note = rec.note
    ? `<span class="rf-note" title="${escapeHtml(rec.note)}">${icon("note")}</span>`
    : "";
  const planChip = plan
    ? `<span class="rf-plan" title="${escapeHtml(plan.title)}">${icon("target")}${escapeHtml(plan.title)}</span>`
    : "";
  return `
    <article class="rec ${running ? "rec-running" : ""}" style="--cat:${cat.color}" data-action="open-record" data-id="${rec.id}" tabindex="0">
      ${
        running
          ? `<button class="rec-stop" data-action="stop-record" data-id="${rec.id}" aria-label="停止计时">${icon("stop")}</button>`
          : ""
      }
      <div class="rec-top">
        <span class="rec-cat"><span class="rc-dot"></span>${escapeHtml(cat.name)}</span>
      </div>
      <div class="rec-title">${escapeHtml(rec.title)}</div>
      <div class="rec-foot">
        ${note}${planChip}
        <span class="rf-dur" ${running ? `data-live-dur data-start="${rec.start}"` : ""}>${
          running ? `计时 ${fmtSeconds(seconds)}` : fmtDuration(minutesBetween(new Date(rec.start), recordEnd(rec, now)))
        }</span>
      </div>
    </article>
  `;
}

function renderBlockView(state, records, ui, now) {
  if (!records.length) {
    return `
      <div class="empty">
        <div class="empty-icon">${icon("clock")}</div>
        <strong>这一天还没有记录</strong>
        <span>时间不会凭空消失。点击右下角的 +，或直接选择分类开始计时。</span>
        <button class="btn primary sm" data-action="open-record">${icon("plus")}记录第一段时间</button>
      </div>`;
  }
  const clusters = clusterRecords(records, now);
  return `
    <div class="tl-list">
      ${clusters
        .map((cluster) => {
          const cols = Math.max(1, cluster.items.length);
          const start = cluster.start;
          const end = cluster.end;
          return `
          <div class="tl-group">
            <div class="tl-times">
              <span class="t-start">${formatTime(start)}</span>
              <span class="t-end">${!cluster.items.some((r) => !r.end) ? formatTime(end) : "进行中"}</span>
            </div>
            <div class="tl-cards" style="grid-template-columns:repeat(${cols},minmax(0,1fr))">
              ${cluster.items.map((rec) => renderRecordCard(state, rec, now)).join("")}
            </div>
          </div>`;
        })
        .join("")}
    </div>
    <button class="btn ghost block" data-action="open-record" style="margin-top:12px;border-style:dashed">${icon("plus")}记录一段时间</button>
  `;
}

function renderDayView(state, records, ui, now) {
  const startHour = Number(state.settings.dayStart) || 0;
  const HOUR_H = 54;
  const totalMin = 1440;
  const height = (totalMin / 60) * HOUR_H;
  const rangeStart = new Date(ui.selectedDate.getFullYear(), ui.selectedDate.getMonth(), ui.selectedDate.getDate(), startHour, 0, 0, 0);
  layoutDay(records, now);

  const hourLabels = [];
  const hourBlocks = [];
  for (let i = 0; i < 24; i += 1) {
    const offsetMin = i * 60;
    const top = (offsetMin / 60) * HOUR_H;
    hourLabels.push(
      `<span class="hour-label" style="top:${top}px">${String((startHour + i) % 24).padStart(2, "0")}:00</span>`
    );
    const absMinutes = offsetMin;
    hourBlocks.push(
      `<button class="hour-block" style="top:${top}px;height:${HOUR_H}px" data-action="new-record-at" data-minutes="${absMinutes}" aria-label="在此时间记录"></button>`
    );
  }

  const events = records
    .map((rec) => {
      const cat = getCategory(state, rec.categoryId);
      const start = new Date(rec.start);
      const end = recordEnd(rec, now);
      const startMin = Math.max(0, (start - rangeStart) / 60000);
      const endMin = Math.min(1440, (end - rangeStart) / 60000);
      if (endMin <= 0 || startMin >= 1440) return "";
      const top = (startMin / 60) * HOUR_H;
      const h = Math.max(20, ((endMin - startMin) / 60) * HOUR_H - 2);
      const left = (rec._col / rec._cols) * 100;
      const width = 100 / rec._cols;
      const running = !rec.end;
      return `
        <div class="day-event ${running ? "running" : ""}" style="--cat:${cat.color};top:${top}px;height:${h}px;left:calc(${left}% + 2px);width:calc(${width}% - 4px);z-index:2"
          data-action="open-record" data-id="${rec.id}" title="${escapeHtml(rec.title)} · ${escapeHtml(cat.name)}">
          <div class="de-title">${escapeHtml(rec.title)}</div>
          <div class="de-time">${formatTime(start)} – ${running ? "进行中" : formatTime(end)}</div>
        </div>`;
    })
    .join("");

  const nowMin = (now - rangeStart) / 60000;
  const showNow = nowMin >= 0 && nowMin <= 1440;
  const nowTop = (nowMin / 60) * HOUR_H;

  return `
    <div class="card day-shell">
      <div class="day-scroll" data-day-scroll>
        <div class="day-inner" style="height:${height}px">
          <div class="day-hours" style="height:${height}px">${hourLabels.join("")}</div>
          <div class="day-canvas" style="height:${height}px;--hour-h:${HOUR_H}px">
            ${hourBlocks.join("")}
            ${events}
            ${
              showNow
                ? `<div class="now-line" data-now-line style="top:${nowTop}px"><span class="now-tag">${formatTime(now)}</span></div>`
                : ""
            }
          </div>
        </div>
      </div>
    </div>
    <div class="tl-toolbar"><span class="tl-date-note">${icon("clock")}点击空白时段即可快速记录</span><span class="tl-date-note">${records.length} 条记录</span></div>
  `;
}

function renderWeekView(state, records, ui, now) {
  const weekStart = Number(state.settings.weekStart) || 1;
  const first = startOfWeek(ui.selectedDate, weekStart);
  const days = Array.from({ length: 7 }, (_, i) => addDays(first, i));
  const startHour = 0;
  const HOUR_H = 34;
  const height = 24 * HOUR_H;

  const heads = days
    .map((d) => {
      const selected = dayKey(d) === dayKey(ui.selectedDate);
      return `
      <button class="week-col-head ${isToday(d) ? "today" : ""} ${selected ? "selected" : ""}" data-action="week-day" data-date="${dayKey(d)}">
        <div class="wh-w">周${weekdayCN[d.getDay()]}</div>
        <div class="wh-d">${d.getDate()}</div>
      </button>`;
    })
    .join("");

  const hourLabels = [];
  for (let h = 0; h < 24; h += 1) {
    hourLabels.push(
      `<span class="week-hour-label" style="top:${h * HOUR_H}px">${String(h).padStart(2, "0")}:00</span>`
    );
  }

  const cols = days
    .map((d) => {
      const { start, end } = {
        start: new Date(d.getFullYear(), d.getMonth(), d.getDate(), startHour),
        end: addDays(d, 1),
      };
      const dayRecords = filterRecords(
        state,
        records.filter((r) => new Date(r.start) < end && recordEnd(r, now) > start),
        ui,
        now
      );
      layoutDay(dayRecords, now);
      const events = dayRecords
        .map((rec) => {
          const cat = getCategory(state, rec.categoryId);
          const s = Math.max(0, (new Date(rec.start) - start) / 60000);
          const e = Math.min(1440, (recordEnd(rec, now) - start) / 60000);
          if (e <= 0 || s >= 1440) return "";
          const top = (s / 60) * HOUR_H;
          const h = Math.max(4, ((e - s) / 60) * HOUR_H);
          const left = (rec._col / rec._cols) * 100;
          const width = 100 / rec._cols;
          return `<div class="week-event ${!rec.end ? "running" : ""}" style="--cat:${cat.color};top:${top}px;height:${h}px;left:calc(${left}% + 1px);width:calc(${width}% - 2px);z-index:2" data-action="open-record" data-id="${rec.id}" title="${escapeHtml(rec.title)}"></div>`;
        })
        .join("");
      const nowTop = ((now - start) / 60000 / 60) * HOUR_H;
      const showNow = isToday(d) && nowTop >= 0 && nowTop <= height;
      return `<div class="week-col" style="height:${height}px;--week-hour-h:${HOUR_H}px">${events}${
        showNow ? `<div class="week-now" style="top:${nowTop}px"></div>` : ""
      }</div>`;
    })
    .join("");

  return `
    <div class="card week-shell">
      <div class="week-scroll" data-week-scroll>
        <div class="week-grid">
          <div class="week-corner"></div>
          ${heads}
          <div class="week-hours" style="height:${height}px">${hourLabels.join("")}</div>
          ${cols}
        </div>
      </div>
    </div>
    <div class="tl-toolbar"><span class="tl-date-note">${icon("calendar")}点击日期进入日视图</span><span class="tl-date-note">重叠记录会并排显示</span></div>
  `;
}

export function renderTimeline(state, ui) {
  const now = new Date();
  const dayStart = Number(state.settings.dayStart) || 0;
  const weekStart = Number(state.settings.weekStart) || 1;
  const allDayRecords = recordsForDay(state, ui.selectedDate, dayStart, now);
  const records = filterRecords(state, allDayRecords, ui, now);
  const total = dayTotalMinutes(state, ui.selectedDate, dayStart, now);
  const running = state.records.find((r) => !r.end);
  const selectedIsToday = isToday(ui.selectedDate);
  const filterActive = (ui.hiddenCategories?.length || 0) > 0 || ui.hideShort;

  const first = startOfWeek(ui.selectedDate, weekStart);
  const days = Array.from({ length: 7 }, (_, i) => addDays(first, i));

  const quickCats = state.categories
    .map((c) => ({
      category: c,
      minutes: allDayRecords
        .filter((r) => r.categoryId === c.id)
        .reduce((s, r) => s + minutesBetween(new Date(r.start), recordEnd(r, now)), 0),
    }))
    .sort((a, b) => b.minutes - a.minutes)
    .slice(0, 8);

  const liveSeconds = running ? Math.max(1, Math.floor((now - new Date(running.start)) / 1000)) : 0;

  const weekStrip = days
    .map((d) => {
      const selected = dayKey(d) === dayKey(ui.selectedDate);
      return `
        <button class="week-cell ${selected ? "selected" : ""} ${isToday(d) ? "today" : ""}" data-action="pick-date" data-date="${dayKey(d)}">
          <span class="wc-w">${weekdayCN[d.getDay()]}</span>
          <span class="wc-d">${d.getDate()}</span>
          <span class="wc-dot"></span>
        </button>`;
    })
    .join("");

  return `
    <header class="page-head tl-hero">
      <div class="tl-hero-top">
        <div>
          <div class="hero-date">
            <h1>${escapeHtml(formatDateCN(ui.selectedDate))}</h1>
            <span class="weekday">周${weekdayCN[ui.selectedDate.getDay()]}</span>
            ${selectedIsToday ? `<span class="today-tag">今天</span>` : ""}
          </div>
          <div class="hero-sub">
            <span class="sum">已记录 <b>${fmtDuration(total)}</b></span>
            <span class="divider"></span>
            <span class="sum">${allDayRecords.length} 条记录</span>
            ${
              running
                ? `<span class="live-pill"><span class="live-dot"></span>进行中 <span data-live-pill data-start="${running.start}">${fmtSeconds(
                    liveSeconds
                  )}</span></span>`
                : ""
            }
          </div>
        </div>
        <div class="hero-actions">
          ${
            !selectedIsToday
              ? `<button class="icon-btn" data-action="today" aria-label="回到今天" title="回到今天">${icon("history")}</button>`
              : ""
          }
          <button class="icon-btn ${filterActive ? "accent" : ""}" data-action="open-filter" aria-label="筛选" title="筛选">${icon("filter")}</button>
          <button class="icon-btn" data-action="jump-date" aria-label="选择日期" title="选择日期">${icon("calendar")}</button>
          <button class="icon-btn accent" data-action="open-record" aria-label="记录时间" title="记录时间">${icon("plus")}</button>
        </div>
      </div>

      <div class="quick-strip">
        ${quickCats
          .map(
            ({ category, minutes }) => `
          <button class="quick-cat" style="--cat:${category.color}" data-action="quick-cat" data-id="${category.id}" title="开始记录 ${escapeHtml(
              category.name
            )}">
            <span class="qc-dot">${escapeHtml(category.name.slice(0, 1))}</span>
            <span>
              <span class="qc-name">${escapeHtml(category.name)}</span><br/>
              <span class="qc-time">${minutes ? fmtDuration(minutes) : "未记录"}</span>
            </span>
            <span class="qc-play">${icon("play")}</span>
          </button>`
          )
          .join("")}
      </div>

      <div class="week-row">
        <button class="week-nav" data-action="prev-week" aria-label="上一周">${icon("chevron-left")}</button>
        <div class="week-strip">${weekStrip}</div>
        <button class="week-nav" data-action="next-week" aria-label="下一周">${icon("chevron-right")}</button>
      </div>

      <div class="tl-toolbar">
        <div class="segmented">
          <button class="seg ${ui.timelineMode === "block" ? "active" : ""}" data-action="tl-mode" data-mode="block">${icon("list")}块视图</button>
          <button class="seg ${ui.timelineMode === "day" ? "active" : ""}" data-action="tl-mode" data-mode="day">${icon("clock")}日视图</button>
          <button class="seg ${ui.timelineMode === "week" ? "active" : ""}" data-action="tl-mode" data-mode="week">${icon("grid")}周视图</button>
        </div>
        <div class="tl-date-note">${icon("layer")}${records.length} 条显示</div>
      </div>
      <input type="date" class="date-jump" data-date-jump value="${dayKey(ui.selectedDate)}" tabindex="-1" aria-hidden="true" />
    </header>

    ${
      ui.timelineMode === "day"
        ? renderDayView(state, records, ui, now)
        : ui.timelineMode === "week"
        ? renderWeekView(state, state.records, ui, now)
        : renderBlockView(state, records, ui, now)
    }
  `;
}
