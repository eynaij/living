import { store } from "./store.js";
import {
  dayTotalMinutes,
  getCategory,
  getPlan,
  todoStats,
} from "./selectors.js";
import { renderTimeline } from "./views/timeline.js";
import { renderStats } from "./views/stats.js";
import { renderTodos } from "./views/todos.js";
import { renderPlans } from "./views/plans.js";
import { renderSettings } from "./views/settings.js";
import {
  openCategorySheet,
  openFilterSheet,
  openPlanDetail,
  openPlanSheet,
  openRecordSheet,
  openTodoSheet,
} from "./sheets.js";
import { closeSheet, confirmSheet, isSheetOpen, toast } from "./ui.js";
import {
  $,
  addMinutes,
  addDays,
  dayKey,
  downloadJSON,
  escapeHtml,
  fmtDuration,
  fmtSeconds,
  formatTime,
  icon,
  isToday,
  parseDayKey,
  readFileAsText,
  startOfDay,
  dateAtMinutes,
} from "./utils.js";

const NAV = [
  { id: "timeline", label: "时间", icon: "clock" },
  { id: "stats", label: "统计", icon: "pie" },
  { id: "todos", label: "待办", icon: "check-square" },
  { id: "plans", label: "计划", icon: "target" },
  { id: "settings", label: "设置", icon: "sliders" },
];

const ui = {
  view: "timeline",
  selectedDate: startOfDay(new Date()),
  timelineMode: "block",
  statsPeriod: "today",
  statsMetric: "duration",
  statsOffset: 0,
  todoFilter: "open",
  planExpanded: new Set(store.state.plans.filter((p) => !p.parentId).map((p) => p.id)),
  hiddenCategories: [],
  hideShort: false,
  dayScrollKey: null,
  dayScrollTop: null,
  weekScrollLeft: 0,
};

/* ------------------------------ theme ------------------------------ */
function resolvedTheme() {
  const t = store.state.settings.theme || "dark";
  if (t === "system") {
    return window.matchMedia("(prefers-color-scheme: light)").matches ? "light" : "dark";
  }
  return t;
}
function applyTheme() {
  const theme = resolvedTheme();
  document.documentElement.dataset.theme = theme;
  document.documentElement.dataset.accent = store.state.settings.accent || "amber";
  const meta = document.querySelector('meta[name="theme-color"]');
  if (meta) meta.setAttribute("content", theme === "light" ? "#f2f2f0" : "#09090c");
}
window.matchMedia("(prefers-color-scheme: light)").addEventListener("change", () => {
  if (store.state.settings.theme === "system") {
    applyTheme();
  }
});

/* ------------------------------ shell ------------------------------ */
function renderSidebar() {
  const state = store.state;
  const now = new Date();
  const total = dayTotalMinutes(state, now, Number(state.settings.dayStart) || 0, now);
  const running = state.records.find((r) => !r.end);
  const openTodos = todoStats(state).open;
  const sidebar = $("#sidebar");
  if (!sidebar) return;
  sidebar.innerHTML = `
    <div class="brand">
      <span class="brand-mark">${icon("clock")}</span>
      <div>
        <div class="brand-name">知时</div>
        <div class="brand-sub">TIME LEDGER</div>
      </div>
    </div>
    <nav style="display:flex;flex-direction:column;gap:4px">
      ${NAV.map(
        (item) => `
        <button class="nav-item ${ui.view === item.id ? "active" : ""}" data-action="nav" data-view="${item.id}">
          ${icon(item.icon)}
          <span>${item.label}</span>
          ${item.id === "todos" && openTodos ? `<span class="nav-count">${openTodos}</span>` : ""}
        </button>`
      ).join("")}
    </nav>
    <div class="sidebar-spacer"></div>
    <div class="sidebar-card">
      <span class="sc-label">TODAY · ${now.getMonth() + 1}/${now.getDate()}</span>
      <span class="sc-value">${fmtDuration(total)} <small>已记录</small></span>
      <div class="sc-run">
        ${
          running
            ? `<span class="sync-dot" style="background:var(--accent);box-shadow:0 0 0 3px var(--accent-soft)"></span>
               <span>${escapeHtml(getCategory(state, running.categoryId).name)} · </span>
               <span data-live-pill data-start="${running.start}">${fmtSeconds(Math.max(1, Math.floor((now - new Date(running.start)) / 1000)))}</span>`
            : `<span class="sync-dot" style="background:var(--faint);box-shadow:none"></span><span>没有进行中的计时</span>`
        }
      </div>
    </div>
    <div class="sidebar-foot">
      <span class="sync-pill"><span class="sync-dot"></span>已同步</span>
      <span>v1.0</span>
    </div>
  `;
}

function renderMobileTopbar() {
  const bar = $("#mobile-topbar");
  if (!bar) return;
  bar.innerHTML = `
    <div class="wordmark">
      <span class="wordmark-mark">${icon("clock")}</span>
      <div>
        <div class="wordmark-text">知时</div>
        <div class="wordmark-sub">TIME LEDGER</div>
      </div>
    </div>
    <div class="topbar-actions">
      <span class="sync-pill"><span class="sync-dot"></span>已同步</span>
      <button class="icon-btn ${ui.view === "settings" ? "accent" : ""}" data-action="nav" data-view="settings" aria-label="设置">${icon("sliders")}</button>
    </div>
  `;
}

function renderTabbar() {
  const bar = $("#tabbar");
  if (!bar) return;
  const items = NAV.filter((n) => n.id !== "settings");
  bar.innerHTML = items
    .map(
      (item) => `
      <button class="tab ${ui.view === item.id ? "active" : ""}" data-action="nav" data-view="${item.id}">
        ${icon(item.icon)}
        <span>${item.label}</span>
      </button>`
    )
    .join("");
}

function renderView() {
  const state = store.state;
  switch (ui.view) {
    case "stats":
      return renderStats(state, ui);
    case "todos":
      return renderTodos(state, ui);
    case "plans":
      return renderPlans(state, ui);
    case "settings":
      return renderSettings(state);
    default:
      return renderTimeline(state, ui);
  }
}

function render({ scrollTop = false } = {}) {
  applyTheme();
  const prevDay = document.querySelector("[data-day-scroll]");
  if (prevDay) ui.dayScrollTop = prevDay.scrollTop;
  const prevWeek = document.querySelector("[data-week-scroll]");
  if (prevWeek) ui.weekScrollLeft = prevWeek.scrollLeft;

  const view = $("#view");
  view.innerHTML = renderView();
  view.classList.remove("enter");
  void view.offsetWidth;
  view.classList.add("enter");

  renderSidebar();
  renderMobileTopbar();
  renderTabbar();

  const fabWrap = $("#fab-wrap");
  if (fabWrap) {
    fabWrap.hidden = ui.view === "settings";
    if (ui.view === "settings") closeFab();
  }

  const dayScroll = view.querySelector("[data-day-scroll]");
  if (dayScroll) {
    const key = `${dayKey(ui.selectedDate)}|${store.state.settings.dayStart}`;
    if (ui.dayScrollKey !== key) {
      const startHour = Number(store.state.settings.dayStart) || 0;
      const now = new Date();
      const nowMinutes = (now - new Date(now.getFullYear(), now.getMonth(), now.getDate(), startHour)) / 60000;
      dayScroll.scrollTop = isToday(ui.selectedDate)
        ? Math.max(0, (nowMinutes / 60) * 54 - 150)
        : 8 * 54;
      ui.dayScrollKey = key;
      ui.dayScrollTop = dayScroll.scrollTop;
    } else if (ui.dayScrollTop != null) {
      dayScroll.scrollTop = ui.dayScrollTop;
    }
  }
  const weekScroll = view.querySelector("[data-week-scroll]");
  if (weekScroll) weekScroll.scrollLeft = ui.weekScrollLeft || 0;

  if (scrollTop) {
    window.scrollTo({ top: 0, behavior: "instant" });
  }
}

function setView(view) {
  if (view !== "settings" && !NAV.some((n) => n.id === view)) return;
  const changed = ui.view !== view;
  ui.view = view;
  closeFab();
  render({ scrollTop: changed });
}

/* ------------------------------- FAB ------------------------------- */
function closeFab() {
  const menu = $("#fab-menu");
  const fab = $("#fab");
  if (menu) menu.hidden = true;
  if (fab) fab.setAttribute("aria-expanded", "false");
}
function toggleFab() {
  const menu = $("#fab-menu");
  const fab = $("#fab");
  if (!menu || !fab) return;
  const open = menu.hidden;
  menu.hidden = !open;
  fab.setAttribute("aria-expanded", String(open));
}
function initFab() {
  const menu = $("#fab-menu");
  if (!menu) return;
  menu.innerHTML = `
    <button data-action="quick-start">
      <span class="fm-icon">${icon("play")}</span>
      <span><span>开始计时</span><br/><span class="fm-desc">立刻记录当下这一刻</span></span>
    </button>
    <button data-action="quick-record">
      <span class="fm-icon">${icon("clock")}</span>
      <span><span>补记时间</span><br/><span class="fm-desc">记录一段已经发生的时间</span></span>
    </button>
    <button data-action="quick-todo">
      <span class="fm-icon">${icon("check-square")}</span>
      <span><span>新建待办</span><br/><span class="fm-desc">把接下来要做的事写下来</span></span>
    </button>
  `;
}

/* ----------------------------- actions ----------------------------- */
function startCategoryTimer(categoryId) {
  const cat = getCategory(store.state, categoryId);
  const now = new Date();
  store.commit(() => {
    for (const other of store.state.records) {
      if (!other.end) {
        const start = new Date(other.start);
        other.end = new Date(Math.max(now.getTime(), start.getTime() + 60000)).toISOString();
      }
    }
    store.state.records.push({
      id: `rec_${Date.now().toString(36)}${Math.random().toString(36).slice(2, 6)}`,
      title: cat.name === "主业" ? "主业 · 专注" : cat.name,
      categoryId,
      start: now.toISOString(),
      end: null,
      note: "",
      planId: "",
    });
  });
  ui.selectedDate = startOfDay(now);
  ui.dayScrollKey = null;
  toast(`开始计时 · ${cat.name}`, "play");
}

function openRecordAction(el) {
  const id = el.dataset.id;
  if (id) {
    const record = store.state.records.find((r) => r.id === id);
    if (record) {
      openRecordSheet({ record });
      return;
    }
  }
  const now = new Date();
  let start;
  let end;
  if (el.dataset.minutes != null) {
    start = dateAtMinutes(ui.selectedDate, Number(el.dataset.minutes));
    end = addMinutes(start, 60);
  } else if (isToday(ui.selectedDate)) {
    end = now;
    start = new Date(now.getTime() - 30 * 60000);
  } else {
    start = dateAtMinutes(ui.selectedDate, 9 * 60);
    end = addMinutes(start, 60);
  }
  openRecordSheet({ defaults: { start, end } });
}

function toggleTodoAction(id) {
  const todo = store.state.todos.find((t) => t.id === id);
  if (!todo) return;
  const willDone = !todo.done;
  store.commit(() => {
    todo.done = willDone;
    todo.completedAt = willDone ? new Date().toISOString() : null;
  });
  toast(
    willDone ? (todo.planId ? "已完成，计划进度已更新" : "已完成") : "已移回进行中",
    willDone ? "check" : "history"
  );
}

const actionHandlers = {
  nav: (el) => setView(el.dataset.view),
  today: () => {
    ui.selectedDate = startOfDay(new Date());
    ui.dayScrollKey = null;
    if (ui.view !== "timeline") {
      setView("timeline");
    } else {
      render();
    }
  },
  "prev-week": () => {
    ui.selectedDate = addDays(ui.selectedDate, -7);
    ui.dayScrollKey = null;
    render();
  },
  "next-week": () => {
    ui.selectedDate = addDays(ui.selectedDate, 7);
    ui.dayScrollKey = null;
    render();
  },
  "pick-date": (el) => {
    ui.selectedDate = parseDayKey(el.dataset.date);
    ui.dayScrollKey = null;
    render();
  },
  "week-day": (el) => {
    ui.selectedDate = parseDayKey(el.dataset.date);
    ui.timelineMode = "day";
    ui.dayScrollKey = null;
    render();
  },
  "jump-date": () => {
    const input = document.querySelector("[data-date-jump]");
    if (!input) return;
    if (typeof input.showPicker === "function") {
      try {
        input.showPicker();
      } catch {
        input.click();
      }
    } else {
      input.click();
    }
  },
  "new-record-at": (el) => {
    const startHour = Number(store.state.settings.dayStart) || 0;
    const day = ui.selectedDate;
    const rangeStart = new Date(day.getFullYear(), day.getMonth(), day.getDate(), startHour, 0, 0, 0);
    const start = addMinutes(rangeStart, Number(el.dataset.minutes));
    openRecordSheet({ defaults: { start, end: addMinutes(start, 60) } });
  },
  "open-record": (el) => openRecordAction(el),
  "quick-cat": (el) => startCategoryTimer(el.dataset.id),
  "stop-record": (el) => {
    const record = store.state.records.find((r) => r.id === el.dataset.id);
    if (!record) return;
    const now = new Date();
    const start = new Date(record.start);
    store.commit(() => {
      record.end = new Date(Math.max(now.getTime(), start.getTime() + 60000)).toISOString();
    });
    toast(`已记录 ${fmtDuration((new Date(record.end) - start) / 60000)}`, "check");
  },
  "tl-mode": (el) => {
    ui.timelineMode = el.dataset.mode;
    ui.dayScrollKey = null;
    render();
  },
  "open-filter": () => openFilterSheet(ui, () => render()),
  "stats-period": (el) => {
    ui.statsPeriod = el.dataset.period;
    ui.statsOffset = 0;
    render();
  },
  "stats-offset": (el) => {
    const delta = Number(el.dataset.delta);
    const next = Math.min(0, (ui.statsOffset || 0) + delta);
    if (next === ui.statsOffset) return;
    ui.statsOffset = next;
    render();
  },
  "stats-metric": (el) => {
    ui.statsMetric = el.dataset.metric;
    render();
  },
  "todo-filter": (el) => {
    ui.todoFilter = el.dataset.filter;
    render();
  },
  "toggle-todo": (el) => toggleTodoAction(el.dataset.id),
  "open-todo": (el) => {
    const id = el.dataset.id;
    const todo = id ? store.state.todos.find((t) => t.id === id) : null;
    openTodoSheet({ todo, defaults: { quadrant: Number(el.dataset.quadrant) || 1 } });
  },
  "new-todo": (el) => openTodoSheet({ defaults: { quadrant: Number(el.dataset.quadrant) || 1 } }),
  "new-plan": (el) => openPlanSheet({ parentId: el.dataset.parent || "" }),
  "open-plan-detail": (el) => openPlanDetail(el.dataset.id),
  "toggle-plan": (el) => {
    const id = el.dataset.id;
    if (ui.planExpanded.has(id)) ui.planExpanded.delete(id);
    else ui.planExpanded.add(id);
    render();
  },
  "new-category": () => openCategorySheet({}),
  "edit-category": (el) => {
    const category = store.state.categories.find((c) => c.id === el.dataset.id);
    if (category) openCategorySheet({ category });
  },
  "set-theme": (el) => {
    store.commit(() => {
      store.state.settings.theme = el.dataset.themeValue;
    });
    applyTheme();
  },
  "set-accent": (el) => {
    store.commit(() => {
      store.state.settings.accent = el.dataset.accentValue;
    });
    applyTheme();
  },
  "export-data": () => {
    downloadJSON(`zhishi-${dayKey(new Date())}.json`, store.exportData());
    toast("数据已导出", "download");
  },
  "import-data": () => {
    confirmSheet({
      title: "导入数据？",
      message: "当前的本机数据会被导入文件覆盖。建议先导出一份备份。",
      warn: "此操作不会合并，而是整体替换。",
      confirmText: "选择文件",
      onConfirm: () => document.getElementById("import-file")?.click(),
    });
  },
  "reset-demo": () => {
    confirmSheet({
      title: "重置为示例数据？",
      message: "当前所有时间记录、待办与计划都会被清空，并恢复到演示数据。",
      warn: "此操作无法撤销。建议先导出一份数据备份。",
      confirmText: "重置数据",
      danger: true,
      onConfirm: () => {
        closeSheet();
        store.resetDemo();
        ui.selectedDate = startOfDay(new Date());
        ui.dayScrollKey = null;
        ui.planExpanded = new Set(store.state.plans.filter((p) => !p.parentId).map((p) => p.id));
        render();
        toast("已重置为示例数据", "history");
      },
    });
  },
  "close-sheet": () => closeSheet(),
  "toggle-fab": () => toggleFab(),
  "quick-start": () => {
    closeFab();
    const workCat =
      store.state.categories.find((c) => c.name === "主业") || store.state.categories[0];
    openRecordSheet({
      defaults: {
        start: new Date(),
        running: true,
        categoryId: workCat?.id,
        title: "专注",
      },
    });
  },
  "quick-record": () => {
    closeFab();
    openRecordAction({ dataset: {} });
  },
  "quick-todo": () => {
    closeFab();
    openTodoSheet({});
  },
};

document.addEventListener("click", (event) => {
  if (!event.target.closest(".fab-wrap")) closeFab();
  const el = event.target.closest("[data-action]");
  if (!el) return;
  const handler = actionHandlers[el.dataset.action];
  if (!handler) return;
  if (el.tagName === "BUTTON" && el.type === "submit" && el.form) return;
  event.preventDefault();
  handler(el);
});

document.addEventListener("keydown", (event) => {
  if (event.key === "Escape") closeFab();
  if (event.key !== "Enter") return;
  const active = document.activeElement;
  if (active && active.matches('[data-action][tabindex]')) {
    event.preventDefault();
    actionHandlers[active.dataset.action]?.(active);
  }
});

document.addEventListener("change", (event) => {
  const el = event.target;
  if (el.matches("[data-setting]")) {
    const key = el.dataset.setting;
    const value = key === "weekStart" || key === "dayStart" ? Number(el.value) : el.value;
    store.commit(() => {
      store.state.settings[key] = value;
    });
    render();
    return;
  }
  if (el.matches("[data-date-jump]")) {
    if (!el.value) return;
    ui.selectedDate = parseDayKey(el.value);
    ui.dayScrollKey = null;
    render();
  }
});

const fileInput = document.getElementById("import-file");
fileInput?.addEventListener("change", async () => {
  const file = fileInput.files?.[0];
  if (!file) return;
  try {
    const text = await readFileAsText(file);
    const data = JSON.parse(text);
    closeSheet();
    store.importData(data);
    ui.selectedDate = startOfDay(new Date());
    ui.dayScrollKey = null;
    ui.planExpanded = new Set(store.state.plans.filter((p) => !p.parentId).map((p) => p.id));
    toast("数据已导入", "upload");
  } catch (err) {
    toast(`导入失败：${err.message || "文件格式不正确"}`, "close");
  } finally {
    fileInput.value = "";
  }
});

/* ---------------------------- live ticker ---------------------------- */
function tick() {
  const now = Date.now();
  document.querySelectorAll("[data-live-dur]").forEach((el) => {
    const seconds = Math.max(1, Math.floor((now - new Date(el.dataset.start).getTime()) / 1000));
    el.textContent = el.classList.contains("rf-dur") ? `计时 ${fmtSeconds(seconds)}` : fmtSeconds(seconds);
  });
  document.querySelectorAll("[data-live-pill]").forEach((el) => {
    const seconds = Math.max(1, Math.floor((now - new Date(el.dataset.start).getTime()) / 1000));
    el.textContent = fmtSeconds(seconds);
  });
}

/* --------------------------- android bridge --------------------------- */
window.ZhishiBack = function () {
  if (isSheetOpen()) {
    closeSheet();
    return true;
  }
  const menu = $("#fab-menu");
  if (menu && !menu.hidden) {
    closeFab();
    return true;
  }
  if (ui.view !== "timeline") {
    setView("timeline");
    return true;
  }
  return false;
};

/* ------------------------------- boot ------------------------------- */
store.subscribe(() => render());
window.addEventListener("zhishi:remote-sync", () => {
  toast("已同步其他标签页的改动", "sync");
});
window.addEventListener("beforeunload", () => {
  const dayScroll = document.querySelector("[data-day-scroll]");
  if (dayScroll) ui.dayScrollTop = dayScroll.scrollTop;
});

initFab();
applyTheme();
render();
setInterval(tick, 1000);
