import { categoryStats, trendDays } from "../selectors.js";
import {
  addDays,
  dayRange,
  escapeHtml,
  fmtDuration,
  formatDateCN,
  formatDateShort,
  icon,
  isToday,
  relativeDayLabel,
  startOfDay,
  startOfWeek,
  sum,
  weekdayCN,
} from "../utils.js";

function getPeriod(state, ui) {
  const now = new Date();
  const offset = Number(ui.statsOffset) || 0;
  const weekStart = Number(state.settings.weekStart) || 1;
  const dayStart = Number(state.settings.dayStart) || 0;
  const period = ui.statsPeriod;
  if (period === "week") {
    const first = addDays(startOfWeek(now, weekStart), offset * 7);
    const start = new Date(first.getFullYear(), first.getMonth(), first.getDate(), 0, 0, 0, 0);
    const end = addDays(start, 7);
    return {
      start,
      end,
      label: offset === 0 ? "本周" : `${formatDateShort(start)} – ${formatDateShort(addDays(end, -1))}`,
      rangeLabel: `${formatDateCN(start)} – ${formatDateCN(addDays(end, -1))}`,
      canNext: offset < 0,
    };
  }
  if (period === "month") {
    const base = new Date(now.getFullYear(), now.getMonth() + offset, 1);
    const start = base;
    const end = new Date(base.getFullYear(), base.getMonth() + 1, 1);
    return {
      start,
      end,
      label: offset === 0 ? "本月" : `${start.getFullYear()}年${start.getMonth() + 1}月`,
      rangeLabel: `${start.getFullYear()}年${start.getMonth() + 1}月`,
      canNext: offset < 0,
    };
  }
  const d = addDays(startOfDay(now), offset);
  const { start, end } = dayRange(d, dayStart);
  return {
    start,
    end,
    label: offset === 0 ? "今天" : relativeDayLabel(d),
    rangeLabel: `${formatDateCN(d)} 周${weekdayCN[d.getDay()]}`,
    canNext: offset < 0,
  };
}

function renderDonut(items, total, metric) {
  const R = 82;
  const CIRC = 2 * Math.PI * R;
  let offset = 0;
  const gap = 0.55;
  const segments = items
    .map((item) => {
      const value = metric === "count" ? item.count : item.minutes;
      const pct = total > 0 ? (value / total) * 100 : 0;
      const len = Math.max(0, pct - gap);
      const dash = `${len} ${100 - len}`;
      const seg = `<circle class="donut-seg" cx="110" cy="110" r="${R}" fill="none" stroke="${item.category.color}"
        stroke-width="24" pathLength="100" stroke-dasharray="${dash}" stroke-dashoffset="${-offset}"
        stroke-linecap="butt"></circle>`;
      offset += pct;
      return seg;
    })
    .join("");
  return `
    <div class="donut-wrap">
      <svg viewBox="0 0 220 220" role="img" aria-label="分类时间占比">
        <circle class="donut-track" cx="110" cy="110" r="${R}" fill="none" stroke-width="24"/>
        ${segments}
      </svg>
      <div class="donut-center">
        <span class="dc-label">${metric === "count" ? "记录数" : "总时长"}</span>
        <span class="dc-value">${metric === "count" ? total : fmtDuration(total)}</span>
        <span class="dc-sub">${metric === "count" ? "次记录" : `${items.length} 个分类`}</span>
      </div>
    </div>`;
}

export function renderStats(state, ui) {
  const now = new Date();
  const period = getPeriod(state, ui);
  const stats = categoryStats(state, period.start, period.end, now);
  const totalMinutes = sum(stats, (s) => s.minutes);
  const totalCount = sum(stats, (s) => s.count);
  const metric = ui.statsMetric === "count" ? "count" : "duration";
  const totalMetric = metric === "count" ? totalCount : totalMinutes;
  const sorted = [...stats].sort((a, b) =>
    metric === "count" ? b.count - a.count : b.minutes - a.minutes
  );
  const maxValue = Math.max(
    1,
    ...sorted.map((s) => (metric === "count" ? s.count : s.minutes))
  );

  const legend = sorted
    .map((item) => {
      const value = metric === "count" ? item.count : item.minutes;
      const pct = totalMetric > 0 ? (value / totalMetric) * 100 : 0;
      return `
      <div class="cat-row" style="--cat:${item.category.color}">
        <div class="cat-avatar">${escapeHtml(item.category.name.slice(0, 1))}</div>
        <div class="cat-info">
          <div class="cat-name-line">
            <span class="cat-name">${escapeHtml(item.category.name)}</span>
            <span class="cat-pct">${pct.toFixed(1)}%</span>
          </div>
          <div class="cat-bar"><i style="width:${(value / maxValue) * 100}%"></i></div>
        </div>
        <div class="cat-right">
          <div class="cat-dur">${metric === "count" ? `${item.count} 次` : fmtDuration(item.minutes)}</div>
          <div class="cat-count">${metric === "count" ? fmtDuration(item.minutes) : `${item.count} 条记录`}</div>
        </div>
      </div>`;
    })
    .join("");

  const trendAnchor = (() => {
    const candidate = addDays(startOfDay(period.end), -1);
    return candidate > startOfDay(now) ? startOfDay(now) : candidate;
  })();
  const trend = trendDays(state, trendAnchor, 7, now);
  const trendMax = Math.max(1, ...trend.map((d) => d.minutes));
  const trendTotal = sum(trend, (d) => d.minutes);

  const trendMarkup = `
    <div class="trend-bars">
      ${trend
        .map((d) => {
          const total = d.minutes;
          const height = total > 0 ? Math.max(5, (total / trendMax) * 84) : 3;
          const stack = d.byCategory
            .filter((c) => c.minutes > 0)
            .map(
              (c) =>
                `<i style="height:${(c.minutes / total) * 100}%;background:${c.category.color}"></i>`
            )
            .join("");
          return `
          <div class="trend-col" title="${formatDateCN(d.date)} · ${fmtDuration(total)}">
            <span class="trend-total">${total ? fmtDuration(total, { compact: true }) : ""}</span>
            <div class="trend-stack" style="height:${height}px">${stack || '<i class="empty-bar"></i>'}</div>
            <span class="trend-label ${isToday(d.date) ? "today" : ""}">周${weekdayCN[d.date.getDay()]}</span>
          </div>`;
        })
        .join("")}
    </div>`;

  return `
    <header class="page-head">
      <div>
        <div class="eyebrow">Insight</div>
        <h1>统计</h1>
        <div class="head-sub">看见时间去了哪里，而不只是过去</div>
      </div>
    </header>

    <section class="card stats-hero">
      <div class="stats-hero-top">
        <div class="segmented">
          <button class="seg ${ui.statsPeriod === "today" ? "active" : ""}" data-action="stats-period" data-period="today">今天</button>
          <button class="seg ${ui.statsPeriod === "week" ? "active" : ""}" data-action="stats-period" data-period="week">本周</button>
          <button class="seg ${ui.statsPeriod === "month" ? "active" : ""}" data-action="stats-period" data-period="month">本月</button>
        </div>
        <div class="stats-period">
          <button class="sp-arrow" data-action="stats-offset" data-delta="-1" aria-label="上一周期">${icon("chevron-left")}</button>
          <span class="sp-label">${escapeHtml(period.label)}</span>
          <button class="sp-arrow" data-action="stats-offset" data-delta="1" aria-label="下一周期" ${period.canNext ? "" : "disabled"}>${icon("chevron-right")}</button>
        </div>
      </div>

      ${
        sorted.length
          ? `<div class="stats-main">
              ${renderDonut(sorted, totalMetric, metric)}
              <div class="stats-legend">${legend}</div>
            </div>`
          : `<div class="stats-main" style="flex-direction:column">
              ${renderDonut([], 0, metric)}
              <div class="empty" style="width:100%;padding:24px">
                <strong>这段时间还没有记录</strong>
                <span>去时间轴记下第一段，统计会在这里慢慢长出来。</span>
              </div>
            </div>`
      }

      <div class="stats-hero-top" style="border-top:1px solid var(--line);padding-top:13px">
        <span style="font-size:10.5px;color:var(--muted)">${escapeHtml(period.rangeLabel)} · ${totalCount} 条记录</span>
        <div class="segmented">
          <button class="seg ${metric === "duration" ? "active" : ""}" data-action="stats-metric" data-metric="duration">时长</button>
          <button class="seg ${metric === "count" ? "active" : ""}" data-action="stats-metric" data-metric="count">次数</button>
        </div>
      </div>
    </section>

    <section class="card trend-card">
      <div class="section-title">
        <h2>最近 7 天</h2>
        <span class="hint">共 ${fmtDuration(trendTotal)}</span>
      </div>
      ${trendMarkup}
    </section>

    <section class="card pad" style="display:flex;gap:12px;align-items:flex-start">
      <span class="setting-icon" style="background:var(--accent-soft);color:var(--accent)">${icon("sparkle")}</span>
      <div>
        <div style="font-size:12px;font-weight:600;margin-bottom:3px">${
          sorted.length ? `这段时间投入最多的是「${escapeHtml(sorted[0].category.name)}」` : "还没有可以复盘的记录"
        }</div>
        <div style="font-size:10.5px;color:var(--muted);line-height:1.65">
          ${
            sorted.length
              ? `共 ${fmtDuration(sorted[0].minutes)}，占 ${((sorted[0].minutes / totalMinutes) * 100).toFixed(
                  1
                )}%。允许时间重叠后，总时长可能超过 24 小时——这才是真实生活。`
              : "先从记录一段真实的时间开始，哪怕只有 15 分钟。"
          }
        </div>
      </div>
    </section>
  `;
}
