import { categoryUsage, todoStats } from "../selectors.js";
import { escapeHtml, icon } from "../utils.js";

const ACCENTS = [
  { id: "amber", color: "#f5c451", name: "琥珀" },
  { id: "azure", color: "#5b9cff", name: "天青" },
  { id: "violet", color: "#a78bfa", name: "暮紫" },
  { id: "mint", color: "#34d399", name: "薄荷" },
  { id: "rose", color: "#fb7185", name: "玫瑰" },
];

export function renderSettings(state) {
  const usage = categoryUsage(state);
  const stats = todoStats(state);
  const storageKb = Math.max(1, Math.round(JSON.stringify(state).length / 1024));
  const theme = state.settings.theme || "dark";

  return `
    <header class="page-head">
      <div>
        <div class="eyebrow">Preferences</div>
        <h1>设置</h1>
        <div class="head-sub">把知时调成适合你的样子</div>
      </div>
    </header>

    <div class="settings-stack">
      <section class="settings-group card">
        <div class="settings-group-head">外观</div>
        <div class="setting-row">
          <span class="setting-icon">${icon("moon")}</span>
          <div class="setting-main">
            <div class="s-name">主题</div>
            <div class="s-desc">深色更适合夜间复盘</div>
          </div>
          <div class="setting-control theme-dots">
            <button class="theme-dot ${theme === "dark" ? "active" : ""}" data-action="set-theme" data-theme-value="dark" aria-label="深色">${icon("moon")}</button>
            <button class="theme-dot ${theme === "light" ? "active" : ""}" data-action="set-theme" data-theme-value="light" aria-label="浅色">${icon("sun")}</button>
            <button class="theme-dot ${theme === "system" ? "active" : ""}" data-action="set-theme" data-theme-value="system" aria-label="跟随系统">${icon("bolt")}</button>
          </div>
        </div>
        <div class="setting-row">
          <span class="setting-icon">${icon("sparkle")}</span>
          <div class="setting-main">
            <div class="s-name">强调色</div>
            <div class="s-desc">按钮、进度与高亮的主色调</div>
          </div>
          <div class="setting-control">
            <div class="swatches">
              ${ACCENTS.map(
                (a) => `<button class="swatch ${state.settings.accent === a.id ? "active" : ""}" style="background:${a.color}" data-action="set-accent" data-accent-value="${a.id}" aria-label="${a.name}" title="${a.name}"></button>`
              ).join("")}
            </div>
          </div>
        </div>
      </section>

      <section class="settings-group card">
        <div class="settings-group-head">时间</div>
        <div class="setting-row">
          <span class="setting-icon">${icon("calendar")}</span>
          <div class="setting-main">
            <div class="s-name">每周起始日</div>
            <div class="s-desc">影响周视图与本周统计</div>
          </div>
          <div class="setting-control">
            <select class="select" data-setting="weekStart">
              <option value="1" ${Number(state.settings.weekStart) === 1 ? "selected" : ""}>周一</option>
              <option value="0" ${Number(state.settings.weekStart) === 0 ? "selected" : ""}>周日</option>
            </select>
          </div>
        </div>
        <div class="setting-row">
          <span class="setting-icon">${icon("clock")}</span>
          <div class="setting-main">
            <div class="s-name">每日起始时</div>
            <div class="s-desc">日视图与「今天」从几点开始</div>
          </div>
          <div class="setting-control">
            <select class="select" data-setting="dayStart">
              ${[0, 1, 2, 3, 4, 5, 6]
                .map(
                  (h) =>
                    `<option value="${h}" ${Number(state.settings.dayStart) === h ? "selected" : ""}>${String(h).padStart(2, "0")}:00</option>`
                )
                .join("")}
            </select>
          </div>
        </div>
      </section>

      <section class="settings-group card">
        <div class="settings-group-head">分类</div>
        <div class="cat-manage">
          ${state.categories
            .map(
              (c) => `
            <div class="cat-manage-row">
              <span class="cat-avatar" style="--cat:${c.color}">${escapeHtml(c.name.slice(0, 1))}</span>
              <span class="cm-name">${escapeHtml(c.name)}</span>
              <span class="cm-count">${usage.get(c.id) || 0} 条记录</span>
              <button class="btn-icon" data-action="edit-category" data-id="${c.id}" aria-label="编辑分类">${icon("pencil")}</button>
            </div>`
            )
            .join("")}
        </div>
        <div class="setting-row">
          <div class="setting-main">
            <div class="s-desc">分类是统计与时间轴的颜色语言。</div>
          </div>
          <button class="btn sm ghost" data-action="new-category">${icon("plus")}新建分类</button>
        </div>
      </section>

      <section class="settings-group card">
        <div class="settings-group-head">数据</div>
        <div class="setting-row">
          <span class="setting-icon">${icon("download")}</span>
          <div class="setting-main">
            <div class="s-name">导出数据</div>
            <div class="s-desc">包含记录、待办、计划与设置，约 ${storageKb} KB</div>
          </div>
          <button class="btn sm ghost" data-action="export-data">导出</button>
        </div>
        <div class="setting-row">
          <span class="setting-icon">${icon("upload")}</span>
          <div class="setting-main">
            <div class="s-name">导入数据</div>
            <div class="s-desc">从知时导出的 JSON 文件恢复</div>
          </div>
          <button class="btn sm ghost" data-action="import-data">导入</button>
        </div>
        <div class="setting-row">
          <span class="setting-icon" style="background:var(--danger-soft);color:var(--danger)">${icon("history")}</span>
          <div class="setting-main">
            <div class="s-name">重置示例数据</div>
            <div class="s-desc">清空当前内容，恢复到 14 天的演示数据</div>
          </div>
          <button class="btn sm danger" data-action="reset-demo">重置</button>
        </div>
      </section>

      <section class="settings-group card">
        <div class="settings-group-head">同步</div>
        <div class="setting-row">
          <span class="setting-icon" style="background:var(--ok-soft);color:var(--ok)">${icon("sync")}</span>
          <div class="setting-main">
            <div class="s-name">本地实时同步</div>
            <div class="s-desc">打开多个标签页时，增删改会通过 BroadcastChannel 即时同步。数据保存在本浏览器，不上传服务器。</div>
          </div>
          <div class="setting-control">
            <span class="sync-pill"><span class="sync-dot"></span>已同步</span>
          </div>
        </div>
        <div class="setting-row">
          <span class="setting-icon">${icon("layer")}</span>
          <div class="setting-main">
            <div class="s-name">当前版本</div>
            <div class="s-desc">修订号 ${state.rev} · ${stats.done}/${stats.total} 个待办已完成</div>
          </div>
          <span class="badge">v2</span>
        </div>
      </section>

      <section class="settings-group card">
        <div class="settings-group-head">关于</div>
        <div class="setting-row">
          <span class="setting-icon" style="background:var(--accent-soft);color:var(--accent)">${icon("clock")}</span>
          <div class="setting-main">
            <div class="s-name">知时 · 时间记录 Web 复刻版</div>
            <div class="s-desc">记录时间，看见成长。支持时间重叠、待办与计时联动、层级计划与统计复盘。</div>
          </div>
          <span class="badge soft">v1.0</span>
        </div>
        <div class="setting-row">
          <span class="setting-icon">${icon("note")}</span>
          <div class="setting-main">
            <div class="s-name">关于这个复刻</div>
            <div class="s-desc">灵感来自「知时 · 时间记录」App，本作为独立实现的 Web 学习复刻，与原作者无关。数据仅保存在你的浏览器中。</div>
          </div>
        </div>
      </section>

      <div class="settings-foot">
        <b>知时</b> · 把时间还给自己<br/>
        Local-first · 无账号 · 无广告
      </div>
    </div>
  `;
}
