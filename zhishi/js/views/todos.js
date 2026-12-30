import { store } from "../store.js";
import { getPlan, todoStats } from "../selectors.js";
import { QUADRANTS } from "../sheets.js";
import {
  dayKey,
  escapeHtml,
  fmtDuration,
  formatDateCN,
  icon,
  parseDayKey,
  relativeDayLabel,
} from "../utils.js";

function dueBadge(todo) {
  if (!todo.due) return "";
  const due = parseDayKey(todo.due);
  const today = new Date();
  const diff = Math.round((due - new Date(today.getFullYear(), today.getMonth(), today.getDate())) / 86400000);
  const label =
    diff === 0 ? "今天到期" : diff === 1 ? "明天到期" : diff === -1 ? "昨天到期" : relativeDayLabel(due);
  const overdue = diff < 0 && !todo.done;
  return `<span class="badge ${overdue ? "warn" : ""}">${icon("calendar")}${escapeHtml(label)}</span>`;
}

function renderTodo(state, todo) {
  const cat = state.categories.find((c) => c.id === todo.categoryId);
  const plan = todo.planId ? getPlan(state, todo.planId) : null;
  return `
    <article class="todo-item ${todo.done ? "done" : ""}">
      <button class="check" data-action="toggle-todo" data-id="${todo.id}" aria-label="${todo.done ? "标记未完成" : "标记完成"}">${icon("check")}</button>
      <div class="ti-body" data-action="open-todo" data-id="${todo.id}">
        <div class="ti-title">${escapeHtml(todo.title)}</div>
        <div class="ti-meta">
          ${
            cat
              ? `<span class="badge" style="color:${cat.color};background:color-mix(in srgb, ${cat.color} 12%, transparent)"><span class="dot" style="width:5px;height:5px;border-radius:50%;background:${cat.color}"></span>${escapeHtml(
                  cat.name
                )}</span>`
              : ""
          }
          ${plan ? `<span class="badge soft" title="${escapeHtml(plan.title)}">${icon("target")}${escapeHtml(plan.title)}</span>` : ""}
          ${todo.done ? "" : dueBadge(todo)}
          ${todo.estimateMin ? `<span class="badge">${icon("clock")}${fmtDuration(todo.estimateMin)}</span>` : ""}
        </div>
      </div>
      <div class="ti-actions">
        <button class="btn-icon" data-action="open-todo" data-id="${todo.id}" aria-label="编辑待办">${icon("pencil")}</button>
      </div>
    </article>`;
}

export function renderTodos(state, ui) {
  const stats = todoStats(state);
  const filter = ui.todoFilter || "open";
  const visible = state.todos.filter((t) =>
    filter === "all" ? true : filter === "done" ? t.done : !t.done
  );
  const sorted = [...visible].sort((a, b) => {
    if (a.done !== b.done) return a.done ? 1 : -1;
    const ad = a.due || "9999-12-31";
    const bd = b.due || "9999-12-31";
    if (ad !== bd) return ad.localeCompare(bd);
    return (a.createdAt || "").localeCompare(b.createdAt || "");
  });

  const quads = QUADRANTS.map((q) => {
    const items = sorted.filter((t) => t.quadrant === q.id);
    const openCount = state.todos.filter((t) => t.quadrant === q.id && !t.done).length;
    return `
      <section class="quad" style="--quad:${q.color}">
        <header class="quad-head">
          <span class="quad-dot"></span>
          <h3>${q.name}</h3>
          <span class="quad-count">${openCount} 待办</span>
          <button class="quad-add" data-action="new-todo" data-quadrant="${q.id}" aria-label="在此象限添加待办">${icon("plus")}</button>
        </header>
        <div class="quad-body">
          ${items.length ? items.map((t) => renderTodo(state, t)).join("") : `<div class="todo-empty">这个象限暂时是空的</div>`}
        </div>
      </section>`;
  }).join("");

  return `
    <header class="page-head">
      <div>
        <div class="eyebrow">Priority</div>
        <h1>待办</h1>
        <div class="head-sub">用四象限想清楚：先做哪件事</div>
      </div>
      <div class="head-actions">
        <button class="icon-btn accent" data-action="new-todo" aria-label="新建待办">${icon("plus")}</button>
      </div>
    </header>

    <section class="card pad">
      <div class="todo-topline">
        <div class="todo-progress">
          <div class="tp-bar"><i style="width:${stats.progress * 100}%"></i></div>
          <span class="tp-text">${stats.done} / ${stats.total} 已完成</span>
        </div>
        <div class="chips">
          <button class="chip ${filter === "open" ? "active" : ""}" data-action="todo-filter" data-filter="open">进行中 ${stats.open}</button>
          <button class="chip ${filter === "all" ? "active" : ""}" data-action="todo-filter" data-filter="all">全部 ${stats.total}</button>
          <button class="chip ${filter === "done" ? "active" : ""}" data-action="todo-filter" data-filter="done">已完成 ${stats.done}</button>
        </div>
      </div>
    </section>

    <div class="quad-grid">${quads}</div>

    <section class="card pad" style="display:flex;gap:12px;align-items:flex-start">
      <span class="setting-icon" style="background:var(--accent-soft);color:var(--accent)">${icon("sparkle")}</span>
      <div>
        <div style="font-size:12px;font-weight:600;margin-bottom:3px">待办不是清单，是注意力的安排</div>
        <div style="font-size:10.5px;color:var(--muted);line-height:1.65">
          完成关联计划的待办，会按预计时长推进计划进度；在时间轴记录真实投入，也会同步计入。
        </div>
      </div>
    </section>
  `;
}
