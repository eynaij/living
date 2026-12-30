import { createSeedState } from "./seed.js";
import { uid } from "./utils.js";

const STORAGE_KEY = "zhishi.state.v2";
const CHANNEL_NAME = "zhishi.sync.v2";

function isValidState(state) {
  return (
    state &&
    typeof state === "object" &&
    state.version === 2 &&
    Array.isArray(state.categories) &&
    Array.isArray(state.plans) &&
    Array.isArray(state.records) &&
    Array.isArray(state.todos) &&
    state.settings
  );
}

function loadState() {
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    if (raw) {
      const parsed = JSON.parse(raw);
      if (isValidState(parsed)) return parsed;
    }
  } catch (err) {
    console.warn("Failed to load 知时 state", err);
  }
  const seeded = createSeedState();
  try {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(seeded));
  } catch (err) {
    console.warn("Failed to persist seed", err);
  }
  return seeded;
}

class Store {
  constructor() {
    this.state = loadState();
    this.listeners = new Set();
    this.tabId = uid("tab");
    this.channel = null;
    if ("BroadcastChannel" in window) {
      this.channel = new BroadcastChannel(CHANNEL_NAME);
      this.channel.addEventListener("message", (event) => this.handleRemote(event.data));
    }
    window.addEventListener("storage", (event) => {
      if (event.key !== STORAGE_KEY || !event.newValue) return;
      try {
        const next = JSON.parse(event.newValue);
        if (isValidState(next)) this.applyRemote(next);
      } catch {
        /* ignore malformed cross-tab payloads */
      }
    });
  }

  subscribe(fn) {
    this.listeners.add(fn);
    return () => this.listeners.delete(fn);
  }

  emit(reason = "local") {
    for (const fn of this.listeners) fn(this.state, reason);
  }

  persist() {
    try {
      localStorage.setItem(STORAGE_KEY, JSON.stringify(this.state));
    } catch (err) {
      console.warn("Failed to persist 知时 state", err);
    }
  }

  commit(mutator, { broadcast = true } = {}) {
    mutator(this.state);
    this.state.rev = (this.state.rev || 0) + 1;
    this.state.updatedAt = Date.now();
    this.persist();
    this.emit("local");
    if (broadcast) {
      this.channel?.postMessage({ type: "state", source: this.tabId, state: this.state });
    }
  }

  replaceState(next, { broadcast = true, reason = "local" } = {}) {
    if (!isValidState(next)) throw new Error("数据格式不正确");
    this.state = {
      ...next,
      rev: (next.rev || 0) + 1,
      updatedAt: Date.now(),
    };
    this.persist();
    this.emit(reason);
    if (broadcast) {
      this.channel?.postMessage({ type: "state", source: this.tabId, state: this.state });
    }
  }

  handleRemote(message) {
    if (!message || message.type !== "state" || message.source === this.tabId) return;
    if (!isValidState(message.state)) return;
    this.applyRemote(message.state);
  }

  applyRemote(next) {
    if (!next || !this.state) return;
    if ((next.rev || 0) <= (this.state.rev || 0)) return;
    this.state = next;
    this.persist();
    this.emit("remote");
    window.dispatchEvent(new CustomEvent("zhishi:remote-sync"));
  }

  resetDemo() {
    const next = createSeedState();
    next.rev = (this.state.rev || 0) + 1;
    this.state = next;
    this.persist();
    this.emit("reset");
    this.channel?.postMessage({ type: "state", source: this.tabId, state: this.state });
  }

  exportData() {
    return { ...this.state, exportedAt: new Date().toISOString() };
  }

  importData(next) {
    if (!isValidState(next)) throw new Error("不是有效的知时数据文件");
    this.replaceState(next, { reason: "import" });
  }
}

export const store = new Store();
