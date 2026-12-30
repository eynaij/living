import { escapeHtml, icon } from "./utils.js";

/* ------------------------------- toast ------------------------------- */
export function toast(message, iconName = "check") {
  const root = document.getElementById("toast-root");
  if (!root) return;
  const el = document.createElement("div");
  el.className = "toast";
  el.innerHTML = `${icon(iconName)}<span>${escapeHtml(message)}</span>`;
  root.appendChild(el);
  const remove = () => {
    el.classList.add("out");
    setTimeout(() => el.remove(), 260);
  };
  setTimeout(remove, 2400);
}

/* ------------------------------- sheet ------------------------------- */
let previousFocus = null;
let escHandler = null;

export function isSheetOpen() {
  return Boolean(document.querySelector("#overlay-root .sheet-backdrop"));
}

export function closeSheet() {
  const overlay = document.getElementById("overlay-root");
  if (!overlay) return;
  overlay.innerHTML = "";
  document.body.style.overflow = "";
  if (escHandler) {
    document.removeEventListener("keydown", escHandler);
    escHandler = null;
  }
  if (previousFocus && typeof previousFocus.focus === "function") {
    previousFocus.focus({ preventScroll: true });
    previousFocus = null;
  }
}

export function openSheet({ title, subtitle = "", body = "", footer = "", onMount, wide = false }) {
  closeSheet();
  previousFocus = document.activeElement;
  const overlay = document.getElementById("overlay-root");
  overlay.innerHTML = `
    <div class="sheet-backdrop" data-sheet-backdrop>
      <section class="sheet" role="dialog" aria-modal="true" aria-label="${escapeHtml(title)}" style="${wide ? "width:min(640px,100%)" : ""}">
        <header class="sheet-head">
          <div class="sh-text">
            <h2>${escapeHtml(title)}</h2>
            ${subtitle ? `<p>${escapeHtml(subtitle)}</p>` : ""}
          </div>
          <button class="sheet-close" data-action="close-sheet" aria-label="关闭">${icon("close")}</button>
        </header>
        <div class="sheet-body">${body}</div>
        ${footer ? `<footer class="sheet-foot">${footer}</footer>` : ""}
      </section>
    </div>
  `;
  document.body.style.overflow = "hidden";

  const backdrop = overlay.querySelector("[data-sheet-backdrop]");
  backdrop.addEventListener("mousedown", (e) => {
    if (e.target === backdrop) closeSheet();
  });
  escHandler = (e) => {
    if (e.key === "Escape") closeSheet();
  };
  document.addEventListener("keydown", escHandler);

  if (onMount) onMount(overlay.querySelector(".sheet"), closeSheet);
  return overlay.querySelector(".sheet");
}

export function confirmSheet({
  title = "确认操作",
  message = "",
  warn = "",
  confirmText = "确认",
  danger = false,
  onConfirm,
}) {
  openSheet({
    title,
    body: `
      <div class="confirm-text">${message}</div>
      ${warn ? `<div class="confirm-warn">${icon("bolt")}<span>${warn}</span></div>` : ""}
    `,
    footer: `
      <button class="btn ghost" data-action="close-sheet">取消</button>
      <button class="btn ${danger ? "danger" : "primary"}" data-confirm>${escapeHtml(confirmText)}</button>
    `,
    onMount: (sheet, close) => {
      sheet.querySelector("[data-confirm]").addEventListener("click", () => {
        close();
        onConfirm?.();
      });
    },
  });
}
