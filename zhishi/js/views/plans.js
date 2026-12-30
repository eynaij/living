import {
  descendantPlanIds,
  getCategory,
  overallProgress,
  planProgress,
  rootPlans,
} from "../selectors.js";
import {
  clippedMinutes,
  dayRange,
  escapeHtml,
  fmtDuration,
  icon,
  recordEnd,
  startOfWeek,
  minutesBetween,
  sum,
} from "../utils.js";

function planLoggedTotal(state, planId, now) {
  const ids = descendantPlanIds(state, planId);
  return state.records.reduce((total, r) => {
    if (!ids.has(r.planId)) return total;
    return total + minutesBetween(new Date(r.start), recordEnd(r, now));
  }, 0);
}

function renderPlanRow(state, ui, plan, depth, cache, now) {
  const children = state.plans.filter((p) => p.parentId === plan.id);
  const expanded = ui.planExpanded.has(plan.id);
  const progress = planProgress(state, plan, now, cache);
  const cat = getCategory(state, plan.categoryId);
  const logged = planLoggedTotal(state, plan.id, now);
  const target = plan.targetMin;
  const meta = target ? `${fmtDuration(logged)} / ${fmtDuration(target)}` : `${fmtDuration(logged)}`;

  return `
    <div class="plan-row ${depth > 0 ? "is-child" : ""}" data-action="open-plan-detail" data-id="${plan.id}" style="padding-left:calc(12px + ${depth} * 17px);--depth:${depth}">
      <button class="plan-toggle ${children.length ? "" : "leaf"} ${expanded ? "" : "collapsed"}" data-action="toggle-plan" data-id="${plan.id}" aria-label="${expanded ? "收起" : "展开"}">
        ${icon("chevron-down")}
      </button>
      <span class="plan-badge" style="--cat:${cat.color}">${escapeHtml(plan.title.slice(0, 1))}</span>
      <div class="plan-main">
        <div class="plan-line">
          <span class="plan-name">${escapeHtml(plan.title)}</span>
          <span class="plan-pct">${progress}%</span>
        </div>
        <div class="plan-bar" style="--cat:${cat.color}"><i style="width:${progress}%"></i></div>
      </div>
      <div class="plan-side">
        <span class="plan-time">${meta}</span>
        <button class="btn-icon" data-action="new-plan" data-parent="${plan.id}" aria-label="新增子计划" title="新增子计划">${icon("plus")}</button>
      </div>
    </div>
    ${
      children.length && expanded
        ? children
            .map((child) => renderPlanRow(state, ui, child, depth + 1, cache, now))
            .join("")
        : ""
    }`;
}

export function renderPlans(state, ui) {
  const now = new Date();
  const roots = rootPlans(state);
  const cache = new Map();
  const progress = overallProgress(state, now);
  const weekStart = Number(state.settings.weekStart) || 1;
  const weekFirst = startOfWeek(now, weekStart);
  const weekEnd = new Date(weekFirst.getFullYear(), weekFirst.getMonth(), weekFirst.getDate() + 7);
  const weekMinutes = state.records.reduce((total, r) => {
    if (!r.planId) return total;
    return total + clippedMinutes(r, weekFirst, weekEnd, now);
  }, 0);
  const root = roots[0];

  const tree = roots.map((p) => renderPlanRow(state, ui, p, 0, cache, now)).join("");

  return `
    <header class="page-head">
      <div>
        <div class="eyebrow">Direction</div>
        <h1>计划</h1>
        <div class="head-sub">从年度目标拆到每天的行动</div>
      </div>
      <div class="head-actions">
        <button class="icon-btn accent" data-action="new-plan" aria-label="新建计划">${icon("plus")}</button>
      </div>
    </header>

    <section class="plan-summary">
      <div class="ps-top">
        <div>
          <div class="ps-label">YEARLY FOCUS</div>
          <div class="ps-title">${escapeHtml(root?.title || "还没有顶级计划")}</div>
        </div>
        <div class="ps-ring">
          <svg viewBox="0 0 60 60">
            <circle cx="30" cy="30" r="25" fill="none" stroke="var(--surface-3)" stroke-width="5"/>
            <circle cx="30" cy="30" r="25" fill="none" stroke="var(--accent)" stroke-width="5" stroke-linecap="round" pathLength="100" stroke-dasharray="${progress} ${100 - progress}"/>
          </svg>
          <span>${progress}%</span>
        </div>
      </div>
      <div class="ps-meta">
        <div class="pm"><b>${fmtDuration(weekMinutes)}</b><span>本周投入</span></div>
        <div class="pm"><b>${state.plans.length}</b><span>个计划</span></div>
        <div class="pm"><b>${state.todos.filter((t) => t.planId && !t.done).length}</b><span>关联待办</span></div>
      </div>
    </section>

    ${
      roots.length
        ? `<section class="card" style="overflow:hidden">
            <div class="section-title" style="padding:14px 15px;margin:0;border-bottom:1px solid var(--line)">
              <h2>计划树</h2>
              <span class="hint">点击查看投入与子计划</span>
            </div>
            <div class="plan-tree">${tree}</div>
          </section>`
        : `<div class="empty">
            <div class="empty-icon">${icon("target")}</div>
            <strong>还没有计划</strong>
            <span>先写下一个年度目标，再把它拆成可以行动的小计划。</span>
            <button class="btn primary sm" data-action="new-plan">${icon("plus")}创建计划</button>
          </div>`
    }

    <section class="card pad" style="display:flex;gap:12px;align-items:flex-start">
      <span class="setting-icon" style="background:var(--accent-soft);color:var(--accent)">${icon("target")}</span>
      <div>
        <div style="font-size:12px;font-weight:600;margin-bottom:3px">让目标落到时间上</div>
        <div style="font-size:10.5px;color:var(--muted);line-height:1.65">
          每个计划都可以关联时间记录与待办。子计划按权重贡献上级进度，真实投入会让进度条自己往前走。
        </div>
      </div>
    </section>
  `;
}
