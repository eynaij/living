import { addDays, dayKey, parseDayKey, startOfDay, uid } from "./utils.js";

const CATEGORIES = [
  { id: "cat_sleep", name: "睡眠", color: "#7c8cf8" },
  { id: "cat_work", name: "主业", color: "#5b9cff" },
  { id: "cat_side", name: "副业", color: "#a78bfa" },
  { id: "cat_learn", name: "学习", color: "#34d399" },
  { id: "cat_english", name: "英语", color: "#a3e635" },
  { id: "cat_code", name: "编程", color: "#2dd4bf" },
  { id: "cat_fun", name: "娱乐", color: "#fb923c" },
  { id: "cat_meal", name: "用餐", color: "#fb7185" },
  { id: "cat_house", name: "家务", color: "#d4a373" },
  { id: "cat_exercise", name: "运动", color: "#22d3ee" },
  { id: "cat_commute", name: "通勤", color: "#94a3b8" },
  { id: "cat_rest", name: "休息", color: "#a1a1aa" },
];

const PLANS = [
  {
    id: "plan_year",
    title: "2026 年度目标",
    parentId: null,
    weight: 100,
    targetMin: null,
    categoryId: "cat_learn",
    note: "把时间投向真正重要的事，少收集，多弄懂。",
  },
  {
    id: "plan_work",
    title: "Q4 核心项目",
    parentId: "plan_year",
    weight: 36,
    targetMin: 7200,
    categoryId: "cat_work",
    note: "季度主线：交付稳定、可衡量的核心功能。",
  },
  {
    id: "plan_work_a",
    title: "需求评审与排期",
    parentId: "plan_work",
    weight: 30,
    targetMin: 900,
    categoryId: "cat_work",
    note: "",
  },
  {
    id: "plan_work_b",
    title: "核心功能开发",
    parentId: "plan_work",
    weight: 70,
    targetMin: 4800,
    categoryId: "cat_work",
    note: "",
  },
  {
    id: "plan_english",
    title: "英语进阶 · 听说自由",
    parentId: "plan_year",
    weight: 16,
    targetMin: 1200,
    categoryId: "cat_english",
    note: "每天 30 分钟精听，周末做一次复述。",
  },
  {
    id: "plan_side",
    title: "副业产品上线",
    parentId: "plan_year",
    weight: 20,
    targetMin: 1800,
    categoryId: "cat_code",
    note: "从原型到可用版本，小步上线。",
  },
  {
    id: "plan_run",
    title: "半马训练计划",
    parentId: "plan_year",
    weight: 12,
    targetMin: 900,
    categoryId: "cat_exercise",
    note: "每周三次，循序渐进。",
  },
  {
    id: "plan_read",
    title: "阅读 12 本书",
    parentId: "plan_year",
    weight: 16,
    targetMin: 1800,
    categoryId: "cat_learn",
    note: "读完之后，留下一页自己的话。",
  },
];

const WORK_AM = ["主业 · 需求评审", "主业 · 深度工作", "主业 · 项目推进", "主业 · 方案设计"];
const WORK_PM = ["主业 · 功能开发", "主业 · 代码评审", "主业 · 问题排查", "主业 · 联调测试"];
const LEARN = ["阅读《深度工作》", "阅读《纳瓦尔宝典》", "课程 · 产品思维", "整理读书笔记"];
const CODE = ["副业 · 产品开发", "副业 · 原型设计", "副业 · 用户访谈"];
const EXERCISE = ["跑步 5 公里", "力量训练", "拉伸与恢复"];
const FUN = ["纪录片 · 地球脉动", "播客 · 代码之外", "和朋友聊天"];
const MEAL = ["早餐", "午餐", "晚餐"];

function makeRecord(day, sh, sm, eh, em, title, categoryId, extra = {}) {
  const start = new Date(day.getFullYear(), day.getMonth(), day.getDate(), sh, sm, 0, 0);
  const end = new Date(day.getFullYear(), day.getMonth(), day.getDate(), eh, em, 0, 0);
  return {
    id: uid("rec"),
    title,
    categoryId,
    start: start.toISOString(),
    end: end.toISOString(),
    note: extra.note || "",
    planId: extra.planId || "",
  };
}

function daySchedule(day) {
  const wd = day.getDay();
  const weekend = wd === 0 || wd === 6;
  const i = day.getDate();
  const records = [];
  const pick = (arr) => arr[i % arr.length];

  if (!weekend) {
    records.push(
      makeRecord(day, 0, 12, 7, 8, "睡眠", "cat_sleep", { note: "7 小时整觉" }),
      makeRecord(day, 7, 22, 7, 48, "早餐", "cat_meal"),
      makeRecord(day, 8, 0, 8, 38, "通勤 · 地铁", "cat_commute", { note: "地铁 4 号线，顺路听播客" })
    );
    if ([1, 3, 5].includes(wd)) {
      records.push(
        makeRecord(day, 8, 6, 8, 30, "播客 · 代码之外", "cat_fun", { note: "与通勤时间重叠" })
      );
    }
    records.push(
      makeRecord(day, 9, 0, 11, 52, pick(WORK_AM), "cat_work", {
        planId: pick(WORK_AM) === "主业 · 需求评审" ? "plan_work_a" : "plan_work_b",
        note: "无会议，专注推进",
      }),
      makeRecord(day, 12, 0, 12, 34, "午餐", "cat_meal"),
      makeRecord(day, 12, 34, 13, 5, "午休", "cat_rest"),
      makeRecord(day, 13, 20, 18, 2, pick(WORK_PM), "cat_work", { planId: "plan_work_b" })
    );
    if ([1, 3, 5].includes(wd)) {
      records.push(makeRecord(day, 18, 20, 19, 2, pick(EXERCISE), "cat_exercise", { planId: "plan_run" }));
    }
    records.push(makeRecord(day, 19, 8, 19, 36, "晚餐", "cat_meal"));
    if ([2, 4].includes(wd)) {
      records.push(makeRecord(day, 19, 40, 19, 58, "整理房间", "cat_house"));
    }
    records.push(makeRecord(day, 20, 0, 20, 52, pick(LEARN), "cat_learn", { planId: "plan_read" }));
    if ([2, 4, 0].includes(wd)) {
      records.push(makeRecord(day, 21, 0, 21, 30, "英语精听 30 分钟", "cat_english", { planId: "plan_english" }));
    }
    if ([1, 3, 5].includes(wd)) {
      records.push(makeRecord(day, 21, 36, 22, 52, pick(CODE), "cat_code", { planId: "plan_side" }));
    }
    records.push(
      makeRecord(day, 22, 58, 23, 18, pick(FUN), "cat_fun"),
      makeRecord(day, 23, 18, 23, 42, "睡前放松", "cat_rest")
    );
  } else {
    records.push(
      makeRecord(day, 0, 45, 8, 5, "睡眠", "cat_sleep", { note: "周末补觉" }),
      makeRecord(day, 8, 25, 8, 55, "早餐", "cat_meal"),
      makeRecord(day, 9, 30, 10, 35, wd === 6 ? "跑步 8 公里" : "骑行 20 公里", "cat_exercise", { planId: "plan_run" }),
      makeRecord(day, 11, 0, 11, 55, pick(LEARN), "cat_learn", { planId: "plan_read" }),
      makeRecord(day, 12, 5, 12, 45, "午餐", "cat_meal"),
      makeRecord(day, 14, 0, 15, 25, pick(FUN), "cat_fun"),
      makeRecord(day, 15, 40, 16, 20, "打扫与收纳", "cat_house"),
      makeRecord(day, 16, 30, 17, 50, pick(CODE), "cat_code", { planId: "plan_side" }),
      makeRecord(day, 18, 20, 18, 55, "晚餐", "cat_meal"),
      makeRecord(day, 20, 0, 21, 5, pick(LEARN), "cat_learn", { planId: "plan_read" })
    );
    if (wd === 0) {
      records.push(makeRecord(day, 21, 15, 21, 45, "英语精听 30 分钟", "cat_english", { planId: "plan_english" }));
    } else {
      records.push(makeRecord(day, 21, 15, 22, 35, "纪录片 · 地球脉动", "cat_fun"));
    }
    records.push(makeRecord(day, 22, 40, 23, 10, "睡前放松", "cat_rest"));
  }
  return records;
}

function runningRecord(now) {
  const h = now.getHours();
  let title = "主业 · 深度工作";
  let categoryId = "cat_work";
  let planId = "plan_work_b";
  let note = "正在专注……";
  if (h < 6) {
    title = "睡眠";
    categoryId = "cat_sleep";
    planId = "";
    note = "夜间休息";
  } else if (h < 9) {
    title = "晨间阅读";
    categoryId = "cat_learn";
    planId = "plan_read";
    note = "早起读几页书";
  } else if (h >= 12 && h < 14) {
    title = "午餐";
    categoryId = "cat_meal";
    planId = "";
    note = "";
  } else if (h >= 18 && h < 20) {
    title = "晚间运动";
    categoryId = "cat_exercise";
    planId = "plan_run";
    note = "动一动，恢复精力";
  } else if (h >= 20 && h < 23) {
    title = "副业 · 产品开发";
    categoryId = "cat_code";
    planId = "plan_side";
    note = "趁晚上推进一小步";
  } else if (h >= 23) {
    title = "夜间阅读";
    categoryId = "cat_learn";
    planId = "plan_read";
    note = "";
  }
  const dayStart = startOfDay(now);
  const start = new Date(Math.max(dayStart.getTime(), now.getTime() - 18 * 60000));
  return {
    id: uid("rec"),
    title,
    categoryId,
    start: start.toISOString(),
    end: null,
    note,
    planId,
  };
}

function seedTodos(today) {
  const d = (offset) => dayKey(addDays(today, offset));
  const created = (offset) => addDays(today, -offset).toISOString();
  return [
    {
      id: uid("todo"),
      title: "完成本周核心需求交付",
      quadrant: 1,
      done: false,
      categoryId: "cat_work",
      planId: "plan_work_b",
      due: d(0),
      estimateMin: 120,
      createdAt: created(2),
    },
    {
      id: uid("todo"),
      title: "回复客户的关键邮件",
      quadrant: 1,
      done: false,
      categoryId: "cat_work",
      planId: "plan_work_b",
      due: d(0),
      estimateMin: 20,
      createdAt: created(1),
    },
    {
      id: uid("todo"),
      title: "修复线上登录异常",
      quadrant: 1,
      done: true,
      categoryId: "cat_code",
      planId: "plan_side",
      due: d(-1),
      estimateMin: 60,
      createdAt: created(3),
      completedAt: created(1),
    },
    {
      id: uid("todo"),
      title: "英语精听 30 分钟",
      quadrant: 2,
      done: false,
      categoryId: "cat_english",
      planId: "plan_english",
      due: d(0),
      estimateMin: 30,
      createdAt: created(2),
    },
    {
      id: uid("todo"),
      title: "副业产品原型评审",
      quadrant: 2,
      done: false,
      categoryId: "cat_code",
      planId: "plan_side",
      due: d(2),
      estimateMin: 45,
      createdAt: created(1),
    },
    {
      id: uid("todo"),
      title: "跑步 8 公里",
      quadrant: 2,
      done: true,
      categoryId: "cat_exercise",
      planId: "plan_run",
      due: d(-1),
      estimateMin: 50,
      createdAt: created(4),
      completedAt: created(2),
    },
    {
      id: uid("todo"),
      title: "阅读 30 页《深度工作》",
      quadrant: 2,
      done: false,
      categoryId: "cat_learn",
      planId: "plan_read",
      due: d(1),
      estimateMin: 30,
      createdAt: created(1),
    },
    {
      id: uid("todo"),
      title: "提交上周差旅报销",
      quadrant: 3,
      done: false,
      categoryId: "cat_work",
      planId: "",
      due: d(1),
      estimateMin: 15,
      createdAt: created(2),
    },
    {
      id: uid("todo"),
      title: "整理周会纪要并同步",
      quadrant: 3,
      done: false,
      categoryId: "cat_work",
      planId: "plan_work_b",
      due: d(0),
      estimateMin: 20,
      createdAt: created(0),
    },
    {
      id: uid("todo"),
      title: "预约牙医复诊",
      quadrant: 3,
      done: false,
      categoryId: "cat_house",
      planId: "",
      due: d(3),
      estimateMin: 10,
      createdAt: created(1),
    },
    {
      id: uid("todo"),
      title: "整理桌面与下载文件夹",
      quadrant: 4,
      done: true,
      categoryId: "cat_house",
      planId: "",
      due: d(-2),
      estimateMin: 15,
      createdAt: created(5),
      completedAt: created(3),
    },
    {
      id: uid("todo"),
      title: "看一集纪录片",
      quadrant: 4,
      done: false,
      categoryId: "cat_fun",
      planId: "",
      due: d(1),
      estimateMin: 45,
      createdAt: created(0),
    },
    {
      id: uid("todo"),
      title: "给绿植浇水",
      quadrant: 4,
      done: false,
      categoryId: "cat_house",
      planId: "",
      due: d(0),
      estimateMin: 5,
      createdAt: created(0),
    },
  ];
}

export function createSeedState(now = new Date()) {
  const today = startOfDay(now);
  const records = [];

  for (let offset = 13; offset >= 1; offset -= 1) {
    records.push(...daySchedule(addDays(today, -offset)));
  }

  const todayEvents = daySchedule(today);
  for (const rec of todayEvents) {
    const start = new Date(rec.start);
    if (start >= now) continue;
    const end = new Date(rec.end);
    const clippedEnd = end > now ? now : end;
    if (clippedEnd.getTime() - start.getTime() < 2 * 60000) continue;
    records.push({ ...rec, end: clippedEnd.toISOString() });
  }
  records.push(runningRecord(now));

  const state = {
    version: 2,
    rev: 1,
    updatedAt: now.getTime(),
    settings: {
      theme: "dark",
      accent: "amber",
      weekStart: 1,
      dayStart: 0,
    },
    categories: CATEGORIES,
    plans: PLANS,
    todos: seedTodos(today),
    records,
  };
  return state;
}

/* Kept exported for tests / potential re-seeding of a single day */
export { daySchedule, CATEGORIES, PLANS };
