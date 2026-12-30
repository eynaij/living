import { store } from "./store.js";
import { getCategory, getPlan, planDailyMinutes, planProgress, planDirectMinutes } from "./selectors.js";
import {
  addDays,
  clamp,
  dayKey,
  escapeHtml,
  fmtDuration,
  formatDateCN,
  formatTime,
  icon,
  parseDateTime,
  relativeDayLabel,
  uid,
} from "./utils.js";
import { closeSheet, confirmSheet, openSheet, toast } from "./ui.js";

const CATEGORY_COLORS = [
  "#7c8cf8", "#5b9cff", "#a78bfa", "#34d399", "#a3e635", "#2dd4bf", "#22d3ee",
  "#fb923c", "#fb7185", "#f5c451", "#d4a373", "#94a3b8", "#a1a1aa", "#e879f9",
];

const QUADRANTS = [
  { id: 1, name: "紧急且重要", desc: "马上做", color: "#ff6b6b" },
  { id: 2, name: "重要不紧急", desc: "计划做", color: "#f5c451" },
  { id: 3, name: "紧急不重要", desc: "尽快处理", color: "#5b9cff" },
  { id: 4, name: "不重要不紧急", desc: "有空再说", color: "#8b8b95" },
];

function flattenPlans(plans, parentId = null, depth = 0, out = []) {
  for (const p of plans.filter((x) => (x.parentId || null) === parentId)) {
    out.push({ plan: p, depth });
    flattenPlans(plans, p.id, depth + 1, out);
  }
  return out;
}

function planOptionLabel(entry) {
  return `${"· ".repeat(entry.depth)}${entry.plan.title}`;
}

function planOptions(state, selected = "", excludeIds = new Set()) {
  return flattenPlans(state.plans)
    .filter((entry) => !excludeIds.has(entry.plan.id))
    .map(
      (entry) =>
        `<option value="${entry.plan.id}" ${entry.plan.id === selected ? "selected" : ""}>${escapeHtml(
          planOptionLabel(entry)
        )}</option>`
    )
    .join("");
}

function categoryPicker(state, selected) {
  return state.categories
    .map(
      (c) => `
      <button type="button" class="picker-option ${c.id === selected ? "selected" : ""}" data-cat-pick="${c.id}" style="--cat:${c.color}">
        <span class="po-dot"></span>${escapeHtml(c.name)}
      </button>`
    )
    .join("");
}

function renderCategoryField(state, selected, idPrefix = "cat") {
  return `
    <div class="field">
      <label>分类</label>
      <input type="hidden" name="categoryId" value="${escapeHtml(selected)}" />
      <div class="picker" data-picker="${idPrefix}">${categoryPicker(state, selected)}</div>
    </div>`;
}

/* ============================== Record ============================== */
export function openRecordSheet({ record = null, defaults = {} } = {}) {
  const state = store.state;
  const now = new Date();
  const editing = Boolean(record);
  const fallbackCategory = state.categories[0]?.id || "";
  const start = record ? new Date(record.start) : defaults.start || new Date(now.getTime() - 30 * 60000);
  const end = record ? (record.end ? new Date(record.end) : null) : defaults.end || now;
  const categoryId = record?.categoryId || defaults.categoryId || fallbackCategory;
  const planId = record?.planId || defaults.planId || "";
  const title = record?.title || defaults.title || "";
  const note = record?.note || "";
  const isRunning = record ? !record.end : Boolean(defaults.running);

  const body = `
    <form id="record-form" autocomplete="off">
      <div class="field">
        <label for="rec-title">做了什么</label>
        <input class="input" id="rec-title" name="title" placeholder="例如：主业 · 深度工作" value="${escapeHtml(title)}" maxlength="80" />
      </div>
      ${renderCategoryField(state, categoryId, "rec")}
      <div class="field">
        <label>日期与时间</label>
        <input class="input" type="date" name="date" value="${dayKey(start)}" />
        <div class="field-row" style="margin-top:8px">
          <div class="field" style="margin:0">
            <input class="input" type="time" name="startTime" value="${formatTime(start)}" />
          </div>
          <div class="field" style="margin:0">
            <input class="input" type="time" name="endTime" value="${end ? formatTime(end) : ""}" ${isRunning ? "disabled" : ""} />
          </div>
        </div>
        <div class="field-hint" data-duration-hint></div>
      </div>
      <div class="field">
        <label style="display:flex;align-items:center;justify-content:space-between">
          <span>进行中</span>
          <span class="switch"><input type="checkbox" name="running" ${isRunning ? "checked" : ""} /><i></i></span>
        </label>
        <div class="field-hint">开启后开始实时计时，结束时间会在停止时自动写入。时间允许重叠，例如通勤时听播客。</div>
      </div>
      <div class="field">
        <label for="rec-plan">关联计划</label>
        <select class="input" id="rec-plan" name="planId">
          <option value="">不关联计划</option>
          ${planOptions(state, planId)}
        </select>
      </div>
      <div class="field">
        <label for="rec-note">备注</label>
        <textarea class="textarea" id="rec-note" name="note" placeholder="补充一点上下文，之后回看会更清晰">${escapeHtml(note)}</textarea>
      </div>
    </form>
  `;

  const footer = `
    ${editing ? `<button class="btn danger" data-delete-record type="button" aria-label="删除记录">${icon("trash")}</button>` : ""}
    <button class="btn ghost" data-action="close-sheet" type="button">取消</button>
    <button class="btn primary" type="submit" form="record-form">${editing ? "保存修改" : isRunning ? "开始计时" : "保存记录"}</button>
  `;

  openSheet({
    title: editing ? "编辑时间记录" : isRunning ? "开始计时" : "记录一段时间",
    subtitle: editing ? "调整分类、时间或关联计划" : "知时允许事件在时间轴上重叠",
    body,
    footer,
    onMount: (sheet, close) => {
      const form = sheet.querySelector("#record-form");
      const runningInput = form.querySelector('input[name="running"]');
      const endInput = form.querySelector('input[name="endTime"]');
      const startInput = form.querySelector('input[name="startTime"]');
      const dateInput = form.querySelector('input[name="date"]');
      const hint = form.querySelector("[data-duration-hint]");
      const titleInput = form.querySelector("#rec-title");

      const updateHint = () => {
        if (runningInput.checked) {
          hint.textContent = "正在计时，停止时会自动记录结束时间。";
          return;
        }
        if (!startInput.value || !endInput.value) {
          hint.textContent = "";
          return;
        }
        const s = parseDateTime(dateInput.value, startInput.value);
        let e = parseDateTime(dateInput.value, endInput.value);
        if (e <= s) e = addDays(e, 1);
        hint.textContent = `时长 ${fmtDuration((e - s) / 60000)}${e.getDate() !== s.getDate() ? "（跨天）" : ""}`;
      };

      runningInput.addEventListener("change", () => {
        endInput.disabled = runningInput.checked;
        updateHint();
        const submit = sheet.querySelector('[type="submit"][form="record-form"]');
        if (submit && !editing) submit.textContent = runningInput.checked ? "开始计时" : "保存记录";
      });
      [startInput, endInput, dateInput].forEach((el) => el.addEventListener("input", updateHint));
      updateHint();

      form.querySelectorAll("[data-cat-pick]").forEach((btn) => {
        btn.addEventListener("click", () => {
          form.querySelector('input[name="categoryId"]').value = btn.dataset.catPick;
          form.querySelectorAll("[data-cat-pick]").forEach((b) => b.classList.toggle("selected", b === btn));
          const cat = getCategory(state, btn.dataset.catPick);
          if (!titleInput.value.trim() || titleInput.dataset.auto === "1") {
            titleInput.value = cat.name === "主业" ? "主业 · 专注" : cat.name;
            titleInput.dataset.auto = "1";
          }
        });
      });
      titleInput.addEventListener("input", () => {
        titleInput.dataset.auto = "0";
      });

      form.addEventListener("submit", (event) => {
        event.preventDefault();
        const titleValue = titleInput.value.trim();
        const catId = form.querySelector('input[name="categoryId"]').value;
        if (!titleValue) {
          toast("请写下这段时间做了什么", "note");
          titleInput.focus();
          return;
        }
        if (!dateInput.value || !startInput.value) {
          toast("请选择开始时间", "clock");
          return;
        }
        const startDate = parseDateTime(dateInput.value, startInput.value);
        let endDate = null;
        if (!runningInput.checked) {
          if (!endInput.value) {
            toast("请选择结束时间，或开启进行中", "clock");
            return;
          }
          endDate = parseDateTime(dateInput.value, endInput.value);
          if (endDate <= startDate) endDate = addDays(endDate, 1);
          if (endDate.getTime() - startDate.getTime() < 60000) {
            toast("结束时间需要晚于开始时间", "clock");
            return;
          }
        }
        const nowTime = new Date();
        if (runningInput.checked) {
          for (const other of state.records) {
            if (!other.end && other.id !== record?.id) {
              const otherStart = new Date(other.start);
              other.end = new Date(
                Math.max(nowTime.getTime(), otherStart.getTime() + 60000)
              ).toISOString();
            }
          }
        }
        store.commit(() => {
          if (record) {
            Object.assign(record, {
              title: titleValue,
              categoryId: catId,
              start: startDate.toISOString(),
              end: endDate ? endDate.toISOString() : null,
              note: form.querySelector("#rec-note").value.trim(),
              planId: form.querySelector("#rec-plan").value,
            });
          } else {
            state.records.push({
              id: uid("rec"),
              title: titleValue,
              categoryId: catId,
              start: startDate.toISOString(),
              end: endDate ? endDate.toISOString() : null,
              note: form.querySelector("#rec-note").value.trim(),
              planId: form.querySelector("#rec-plan").value,
            });
          }
        });
        close();
        toast(editing ? "记录已更新" : runningInput.checked ? "开始计时" : "已记录这段时间", "clock");
      });

      const deleteBtn = sheet.querySelector("[data-delete-record]");
      if (deleteBtn) {
        deleteBtn.addEventListener("click", () => {
          confirmSheet({
            title: "删除这条记录？",
            message: `「${escapeHtml(record.title)}」将从时间轴与统计中移除。`,
            warn: "删除后无法恢复。",
            confirmText: "删除记录",
            danger: true,
            onConfirm: () => {
              store.commit(() => {
                state.records = state.records.filter((r) => r.id !== record.id);
              });
              toast("记录已删除", "trash");
            },
          });
        });
      }
    },
  });
}

/* =============================== Todo =============================== */
export function openTodoSheet({ todo = null, defaults = {} } = {}) {
  const state = store.state;
  const editing = Boolean(todo);
  const quad = todo?.quadrant || defaults.quadrant || 1;
  const catId = todo?.categoryId || defaults.categoryId || state.categories[1]?.id || state.categories[0]?.id;
  const planId = todo?.planId || defaults.planId || "";
  const title = todo?.title || "";
  const due = todo?.due || defaults.due || dayKey(new Date());
  const estimate = todo?.estimateMin ?? 30;
  const done = Boolean(todo?.done);

  const body = `
    <form id="todo-form" autocomplete="off">
      <div class="field">
        <label for="todo-title">待办事项</label>
        <input class="input" id="todo-title" name="title" placeholder="例如：完成本周核心需求交付" value="${escapeHtml(title)}" maxlength="90" />
      </div>
      <div class="field">
        <label>四象限</label>
        <input type="hidden" name="quadrant" value="${quad}" />
        <div class="quad-picker" data-quad-picker>
          ${QUADRANTS.map(
            (q) => `
            <button type="button" class="quad-option ${q.id === quad ? "selected" : ""}" data-quad-pick="${q.id}" style="--quad:${q.color}">
              <span class="qo-name">${q.name}</span>
              <span class="qo-desc">${q.desc}</span>
            </button>`
          ).join("")}
        </div>
      </div>
      ${renderCategoryField(state, catId, "todo")}
      <div class="field">
        <label for="todo-plan">关联计划</label>
        <select class="input" id="todo-plan" name="planId">
          <option value="">不关联计划</option>
          ${planOptions(state, planId)}
        </select>
      </div>
      <div class="field-row">
        <div class="field">
          <label for="todo-due">截止日期</label>
          <input class="input" type="date" id="todo-due" name="due" value="${due}" />
        </div>
        <div class="field">
          <label for="todo-estimate">预计时长（分钟）</label>
          <input class="input" type="number" id="todo-estimate" name="estimate" min="0" max="1440" step="5" value="${estimate}" />
        </div>
      </div>
      ${
        editing
          ? `<div class="field" style="margin-top:14px">
              <label style="display:flex;align-items:center;justify-content:space-between">
                <span>已完成</span>
                <span class="switch"><input type="checkbox" name="done" ${done ? "checked" : ""} /><i></i></span>
              </label>
            </div>`
          : ""
      }
    </form>
  `;
  const footer = `
    ${editing ? `<button class="btn danger" data-delete-todo type="button" aria-label="删除待办">${icon("trash")}</button>` : ""}
    <button class="btn ghost" data-action="close-sheet" type="button">取消</button>
    <button class="btn primary" type="submit" form="todo-form">${editing ? "保存修改" : "添加待办"}</button>
  `;

  openSheet({
    title: editing ? "编辑待办" : "新建待办",
    subtitle: "待办与计时联动，完成后会推进关联计划",
    body,
    footer,
    onMount: (sheet, close) => {
      const form = sheet.querySelector("#todo-form");
      form.querySelectorAll("[data-quad-pick]").forEach((btn) => {
        btn.addEventListener("click", () => {
          form.querySelector('input[name="quadrant"]').value = btn.dataset.quadPick;
          form.querySelectorAll("[data-quad-pick]").forEach((b) => b.classList.toggle("selected", b === btn));
        });
      });
      form.querySelectorAll("[data-cat-pick]").forEach((btn) => {
        btn.addEventListener("click", () => {
          form.querySelector('input[name="categoryId"]').value = btn.dataset.catPick;
          form.querySelectorAll("[data-cat-pick]").forEach((b) => b.classList.toggle("selected", b === btn));
        });
      });
      form.addEventListener("submit", (event) => {
        event.preventDefault();
        const titleValue = form.querySelector("#todo-title").value.trim();
        if (!titleValue) {
          toast("请填写待办内容", "note");
          return;
        }
        const payload = {
          title: titleValue,
          quadrant: Number(form.querySelector('input[name="quadrant"]').value),
          categoryId: form.querySelector('input[name="categoryId"]').value,
          planId: form.querySelector("#todo-plan").value,
          due: form.querySelector("#todo-due").value,
          estimateMin: clamp(Number(form.querySelector("#todo-estimate").value) || 0, 0, 1440),
        };
        const doneNow = editing ? form.querySelector('input[name="done"]').checked : false;
        store.commit(() => {
          if (todo) {
            Object.assign(todo, payload, {
              done: doneNow,
              completedAt: doneNow ? todo.completedAt || new Date().toISOString() : null,
            });
          } else {
            state.todos.push({
              id: uid("todo"),
              ...payload,
              done: false,
              createdAt: new Date().toISOString(),
              completedAt: null,
            });
          }
        });
        close();
        toast(editing ? "待办已更新" : "待办已添加", "check-square");
      });

      const deleteBtn = sheet.querySelector("[data-delete-todo]");
      if (deleteBtn) {
        deleteBtn.addEventListener("click", () => {
          confirmSheet({
            title: "删除这个待办？",
            message: `「${escapeHtml(todo.title)}」将被永久删除。`,
            confirmText: "删除待办",
            danger: true,
            onConfirm: () => {
              store.commit(() => {
                state.todos = state.todos.filter((t) => t.id !== todo.id);
              });
              toast("待办已删除", "trash");
            },
          });
        });
      }
    },
  });
}

/* =============================== Plan =============================== */
export function openPlanSheet({ plan = null, parentId = "" } = {}) {
  const state = store.state;
  const editing = Boolean(plan);
  const exclude = new Set();
  if (plan) {
    exclude.add(plan.id);
    let changed = true;
    while (changed) {
      changed = false;
      for (const p of state.plans) {
        if (p.parentId && exclude.has(p.parentId) && !exclude.has(p.id)) {
          exclude.add(p.id);
          changed = true;
        }
      }
    }
  }
  const selectedParent = plan ? plan.parentId || "" : parentId || "";
  const catId = plan?.categoryId || state.categories[1]?.id || state.categories[0]?.id;
  const targetHours = plan?.targetMin ? (plan.targetMin / 60).toFixed(plan.targetMin % 60 ? 1 : 0) : "";

  const body = `
    <form id="plan-form" autocomplete="off">
      <div class="field">
        <label for="plan-title">计划名称</label>
        <input class="input" id="plan-title" placeholder="例如：半马训练计划" value="${escapeHtml(plan?.title || "")}" maxlength="80" />
      </div>
      <div class="field">
        <label for="plan-parent">上级计划</label>
        <select class="input" id="plan-parent">
          <option value="">作为顶级计划</option>
          ${planOptions(state, selectedParent, exclude)}
        </select>
        <div class="field-hint">支持无限层级。子计划可按权重为上级贡献进度。</div>
      </div>
      <div class="field-row">
        <div class="field">
          <label for="plan-weight">权重</label>
          <input class="input" id="plan-weight" type="number" min="1" max="100" step="1" value="${plan?.weight || 20}" />
        </div>
        <div class="field">
          <label for="plan-target">目标时长（小时）</label>
          <input class="input" id="plan-target" type="number" min="0" step="0.5" placeholder="留空表示不按时间计算" value="${targetHours}" />
        </div>
      </div>
      ${renderCategoryField(state, catId, "plan")}
      <div class="field">
        <label for="plan-note">备注</label>
        <textarea class="textarea" id="plan-note" placeholder="为什么做这件事？完成的定义是什么？">${escapeHtml(plan?.note || "")}</textarea>
      </div>
    </form>
  `;
  const footer = `
    ${editing ? `<button class="btn danger" data-delete-plan type="button" aria-label="删除计划">${icon("trash")}</button>` : ""}
    <button class="btn ghost" data-action="close-sheet" type="button">取消</button>
    <button class="btn primary" type="submit" form="plan-form">${editing ? "保存修改" : "创建计划"}</button>
  `;

  openSheet({
    title: editing ? "编辑计划" : "新建计划",
    subtitle: "从年度目标到每日行动，让进度可见",
    body,
    footer,
    onMount: (sheet, close) => {
      const form = sheet.querySelector("#plan-form");
      form.querySelectorAll("[data-cat-pick]").forEach((btn) => {
        btn.addEventListener("click", () => {
          form.querySelector('input[name="categoryId"]').value = btn.dataset.catPick;
          form.querySelectorAll("[data-cat-pick]").forEach((b) => b.classList.toggle("selected", b === btn));
        });
      });
      form.addEventListener("submit", (event) => {
        event.preventDefault();
        const titleValue = form.querySelector("#plan-title").value.trim();
        if (!titleValue) {
          toast("请填写计划名称", "note");
          return;
        }
        const target = Number(form.querySelector("#plan-target").value);
        const payload = {
          title: titleValue,
          parentId: form.querySelector("#plan-parent").value || null,
          weight: clamp(Number(form.querySelector("#plan-weight").value) || 1, 1, 100),
          targetMin: target > 0 ? Math.round(target * 60) : null,
          categoryId: form.querySelector('input[name="categoryId"]').value,
          note: form.querySelector("#plan-note").value.trim(),
        };
        store.commit(() => {
          if (plan) {
            Object.assign(plan, payload);
          } else {
            state.plans.push({ id: uid("plan"), ...payload });
          }
        });
        close();
        toast(editing ? "计划已更新" : "计划已创建", "target");
      });

      const deleteBtn = sheet.querySelector("[data-delete-plan]");
      if (deleteBtn) {
        deleteBtn.addEventListener("click", () => {
          const children = state.plans.filter((p) => p.parentId === plan.id);
          confirmSheet({
            title: "删除这个计划？",
            message: `「${escapeHtml(plan.title)}」将被删除，相关的时间记录与待办会解除关联。${
              children.length ? ` ${children.length} 个子计划将上移一级。` : ""
            }`,
            warn: "删除后无法恢复。",
            confirmText: "删除计划",
            danger: true,
            onConfirm: () => {
              store.commit(() => {
                state.plans = state.plans.filter((p) => p.id !== plan.id);
                for (const p of state.plans) {
                  if (p.parentId === plan.id) p.parentId = plan.parentId || null;
                }
                for (const r of state.records) if (r.planId === plan.id) r.planId = "";
                for (const t of state.todos) if (t.planId === plan.id) t.planId = "";
              });
              toast("计划已删除", "trash");
            },
          });
        });
      }
    },
  });
}

/* ============================ Plan detail ============================ */
export function openPlanDetail(planId) {
  const state = store.state;
  const plan = getPlan(state, planId);
  if (!plan) return;
  const progress = planProgress(state, plan);
  const children = state.plans.filter((p) => p.parentId === plan.id);
  const logged = planDirectMinutes(state, planId);
  const daily = planDailyMinutes(state, planId, 7);
  const maxDaily = Math.max(...daily.map((d) => d.minutes), 1);
  const cat = getCategory(state, plan.categoryId);
  const linkedTodos = state.todos.filter((t) => t.planId === planId);
  const openTodos = linkedTodos.filter((t) => !t.done).length;

  const spark = daily
    .map(
      (d) => `
      <div class="sp-col">
        <div class="sp-bar ${d.minutes ? "" : "zero"}" style="height:${d.minutes ? Math.max(3, (d.minutes / maxDaily) * 100) : 2}%"></div>
        <span class="sp-lbl">${d.date.getDate()}</span>
      </div>`
    )
    .join("");

  const childRows = children.length
    ? children
        .map((child) => {
          const p = planProgress(state, child);
          return `
          <div class="link-row pd-child" data-child="${child.id}" style="cursor:pointer">
            <span class="lr-label" style="display:flex;align-items:center;gap:7px">
              <span style="width:6px;height:6px;border-radius:2px;background:${getCategory(state, child.categoryId).color}"></span>
              ${escapeHtml(child.title)}
            </span>
            <span class="lr-value">${p}%</span>
          </div>`;
        })
        .join("")
    : `<div class="link-row"><span class="lr-label">子计划</span><span class="lr-value">暂无</span></div>`;

  openSheet({
    title: "计划详情",
    body: `
      <div class="plan-detail-head">
        <div class="plan-badge" style="--cat:${cat.color}">${escapeHtml(plan.title.slice(0, 1))}</div>
        <div style="flex:1;min-width:0">
          <h3>${escapeHtml(plan.title)}</h3>
          <p>${escapeHtml(cat.name)} · ${plan.targetMin ? `目标 ${fmtDuration(plan.targetMin)}` : "不按时间计量"}</p>
        </div>
        <div class="ps-ring" style="width:52px;height:52px">
          <svg viewBox="0 0 60 60">
            <circle cx="30" cy="30" r="25" fill="none" stroke="var(--surface-3)" stroke-width="5"/>
            <circle cx="30" cy="30" r="25" fill="none" stroke="${cat.color}" stroke-width="5" stroke-linecap="round"
              pathLength="100" stroke-dasharray="${progress} ${100 - progress}" />
          </svg>
          <span style="font-size:11px">${progress}%</span>
        </div>
      </div>
      <div class="detail-grid">
        <div class="detail-box"><div class="db-label">已投入</div><div class="db-value">${fmtDuration(logged)}</div></div>
        <div class="detail-box"><div class="db-label">未完成待办</div><div class="db-value">${openTodos} 项</div></div>
      </div>
      <div class="section-title"><h2>最近 7 天投入</h2><span class="hint">${fmtDuration(daily.reduce((s, d) => s + d.minutes, 0))}</span></div>
      <div class="plan-spark">${spark}</div>
      <div class="section-title" style="margin-top:18px"><h2>子计划</h2><span class="hint">${children.length} 个</span></div>
      <div>${childRows}</div>
      ${plan.note ? `<div class="section-title" style="margin-top:18px"><h2>备注</h2></div><div class="detail-note">${escapeHtml(plan.note)}</div>` : ""}
    `,
    footer: `
      <button class="btn ghost" data-action="close-sheet" type="button">关闭</button>
      <button class="btn" data-add-child type="button">新增子计划</button>
      <button class="btn primary" data-edit-plan type="button">编辑计划</button>
    `,
    onMount: (sheet, close) => {
      sheet.querySelector("[data-edit-plan]").addEventListener("click", () => {
        close();
        openPlanSheet({ plan });
      });
      sheet.querySelector("[data-add-child]").addEventListener("click", () => {
        close();
        openPlanSheet({ parentId: plan.id });
      });
      sheet.querySelectorAll("[data-child]").forEach((row) => {
        row.addEventListener("click", () => {
          close();
          openPlanDetail(row.dataset.child);
        });
      });
    },
  });
}

/* ============================= Category ============================= */
export function openCategorySheet({ category = null } = {}) {
  const state = store.state;
  const editing = Boolean(category);
  const used = state.records.filter((r) => r.categoryId === category?.id).length;

  openSheet({
    title: editing ? "编辑分类" : "新建分类",
    subtitle: "为不同的时间投入设置专属颜色",
    body: `
      <form id="cat-form">
        <div class="field">
          <label for="cat-name">分类名称</label>
          <input class="input" id="cat-name" maxlength="20" placeholder="例如：阅读" value="${escapeHtml(category?.name || "")}" />
        </div>
        <div class="field">
          <label>颜色</label>
          <input type="hidden" name="color" value="${category?.color || CATEGORY_COLORS[0]}" />
          <div class="picker" data-color-picker>
            ${CATEGORY_COLORS.map(
              (color) => `
              <button type="button" class="picker-option ${color === (category?.color || CATEGORY_COLORS[0]) ? "selected" : ""}" data-color-pick="${color}" style="--cat:${color};padding:0;width:34px;height:34px;justify-content:center">
                <span class="po-dot" style="width:14px;height:14px"></span>
              </button>`
            ).join("")}
          </div>
        </div>
      </form>
    `,
    footer: `
      ${editing ? `<button class="btn danger" data-delete-cat type="button">${icon("trash")}</button>` : ""}
      <button class="btn ghost" data-action="close-sheet" type="button">取消</button>
      <button class="btn primary" type="submit" form="cat-form">${editing ? "保存" : "创建分类"}</button>
    `,
    onMount: (sheet, close) => {
      const form = sheet.querySelector("#cat-form");
      form.querySelectorAll("[data-color-pick]").forEach((btn) => {
        btn.addEventListener("click", () => {
          form.querySelector('input[name="color"]').value = btn.dataset.colorPick;
          form.querySelectorAll("[data-color-pick]").forEach((b) => b.classList.toggle("selected", b === btn));
        });
      });
      form.addEventListener("submit", (event) => {
        event.preventDefault();
        const name = form.querySelector("#cat-name").value.trim();
        if (!name) {
          toast("请填写分类名称", "note");
          return;
        }
        const color = form.querySelector('input[name="color"]').value;
        store.commit(() => {
          if (category) {
            category.name = name;
            category.color = color;
          } else {
            state.categories.push({ id: uid("cat"), name, color });
          }
        });
        close();
        toast(editing ? "分类已更新" : "分类已创建", "sparkle");
      });

      const deleteBtn = sheet.querySelector("[data-delete-cat]");
      if (deleteBtn) {
        deleteBtn.addEventListener("click", () => {
          if (state.categories.length <= 1) {
            toast("至少保留一个分类", "filter");
            return;
          }
          confirmSheet({
            title: "删除这个分类？",
            message: `「${escapeHtml(category.name)}」下的 ${used} 条记录会移动到「其他」。`,
            warn: "删除后无法恢复。",
            confirmText: "删除分类",
            danger: true,
            onConfirm: () => {
              store.commit(() => {
                let other = state.categories.find((c) => c.id === "cat_other" && c.id !== category.id);
                if (!other) {
                  other = { id: "cat_other", name: "其他", color: "#8b8b95" };
                  state.categories.push(other);
                }
                for (const r of state.records) if (r.categoryId === category.id) r.categoryId = other.id;
                for (const t of state.todos) if (t.categoryId === category.id) t.categoryId = other.id;
                for (const p of state.plans) if (p.categoryId === category.id) p.categoryId = other.id;
                state.categories = state.categories.filter((c) => c.id !== category.id);
              });
              toast("分类已删除", "trash");
            },
          });
        });
      }
    },
  });
}

/* ============================== Filter ============================== */
export function openFilterSheet(ui, onChange) {
  const state = store.state;
  const hidden = new Set(ui.hiddenCategories || []);
  const body = `
    <div class="section-title"><h2>显示的分类</h2><button class="link" data-filter-all type="button">全部显示</button></div>
    <div class="filter-list">
      ${state.categories
        .map(
          (c) => `
        <label class="filter-item" style="--cat:${c.color}">
          <span class="fi-dot"></span>
          <span class="fi-name">${escapeHtml(c.name)}</span>
          <input type="checkbox" data-filter-cat="${c.id}" ${hidden.has(c.id) ? "" : "checked"} />
        </label>`
        )
        .join("")}
    </div>
    <div class="setting-row" style="padding-left:0;padding-right:0;margin-top:8px">
      <div class="setting-main">
        <div class="s-name">隐藏短记录</div>
        <div class="s-desc">少于 5 分钟的记录不显示，但会计入统计</div>
      </div>
      <div class="setting-control">
        <span class="switch"><input type="checkbox" data-hide-short ${ui.hideShort ? "checked" : ""} /><i></i></span>
      </div>
    </div>
  `;
  openSheet({
    title: "筛选时间轴",
    subtitle: "只看你现在关心的部分",
    body,
    footer: `<button class="btn primary block" data-action="close-sheet" type="button">完成</button>`,
    onMount: (sheet) => {
      const sync = () => {
        ui.hiddenCategories = state.categories
          .filter((c) => !sheet.querySelector(`[data-filter-cat="${c.id}"]`).checked)
          .map((c) => c.id);
        ui.hideShort = sheet.querySelector("[data-hide-short]").checked;
        onChange();
      };
      sheet.querySelectorAll("[data-filter-cat]").forEach((input) => input.addEventListener("change", sync));
      sheet.querySelector("[data-hide-short]").addEventListener("change", sync);
      sheet.querySelector("[data-filter-all]").addEventListener("click", () => {
        sheet.querySelectorAll("[data-filter-cat]").forEach((i) => (i.checked = true));
        sync();
      });
    },
  });
}

export { QUADRANTS, CATEGORY_COLORS, flattenPlans };
