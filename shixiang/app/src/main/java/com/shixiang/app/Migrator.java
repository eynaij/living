package com.shixiang.app;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class Migrator {
    public static final class Result {
        public String source = "";
        public int goals = 0;
        public int tasks = 0;
        public int links = 0;
        public int entries = 0;
        public int reviews = 0;
        public int skipped = 0;

        public String summary() {
            StringBuilder sb = new StringBuilder();
            sb.append("来源：").append(source).append("\n");
            if ("时序".equals(source)) {
                sb.append("· 目标 ").append(goals).append(" 个\n");
                sb.append("· 时间记录 ").append(entries).append(" 条\n");
                sb.append("· 复盘笔记 ").append(reviews).append(" 条\n");
            } else {
                sb.append("· 目标 ").append(goals).append(" 个\n");
                sb.append("· 事项 ").append(tasks).append(" 条\n");
                sb.append("· 联系 ").append(links).append(" 条\n");
            }
            if (skipped > 0) {
                sb.append("· 跳过重复或无效记录 ").append(skipped).append(" 条\n");
            }
            sb.append("\n导入内容已保存，可到「目标」「记录」「导图」页查看。");
            return sb.toString();
        }
    }

    private Migrator() {
    }

    public static Result importJson(Store store, String raw, boolean replace) throws Exception {
        JSONObject root = new JSONObject(raw);
        boolean hasTitleGoals = hasGoalField(root, "title");
        boolean hasNameGoals = hasGoalField(root, "name");
        boolean isOwnBackup = hasTitleGoals && root.has("entries");
        if (isOwnBackup) {
            throw new IllegalArgumentException("这是时象自己的备份格式，请选择从「时序」或「四象」导出的文件。");
        }
        boolean isSixiang = hasTitleGoals || root.has("tasks") || root.has("links");
        boolean isShixu = root.has("entries") || hasNameGoals || root.has("reviews");
        if (!isSixiang && !isShixu) {
            throw new IllegalArgumentException("无法识别该文件，请选择从「时序」或「四象」导出的 JSON 备份。");
        }

        Result result = new Result();
        store.startBulk();
        try {
            if (replace) {
                store.clearAll();
            }
            if (isSixiang) {
                result.source = "四象";
                importSixiang(store, root, result);
            } else {
                result.source = "时序";
                importShixu(store, root, result);
            }
        } finally {
            store.endBulk();
        }
        return result;
    }

    private static boolean hasGoalField(JSONObject root, String field) {
        JSONArray goals = root.optJSONArray("goals");
        if (goals == null) {
            return false;
        }
        for (int i = 0; i < goals.length(); i++) {
            JSONObject o = goals.optJSONObject(i);
            if (o != null && o.has(field)) {
                return true;
            }
        }
        return false;
    }

    private static void importSixiang(Store store, JSONObject root, Result result) {
        Map<String, String> idMap = new HashMap<>();
        JSONArray goals = root.optJSONArray("goals");
        if (goals != null) {
            for (int i = 0; i < goals.length(); i++) {
                JSONObject o = goals.optJSONObject(i);
                if (o == null) {
                    continue;
                }
                Goal parsed = Goal.fromJson(o);
                if (parsed.title.trim().isEmpty()) {
                    result.skipped++;
                    continue;
                }
                Goal existing = findSameGoal(store, parsed);
                if (existing != null) {
                    idMap.put(parsed.id, existing.id);
                    result.skipped++;
                    continue;
                }
                String oldId = parsed.id;
                parsed.id = store.newId();
                if (parsed.createdAt == 0L) {
                    parsed.createdAt = System.currentTimeMillis();
                }
                if (parsed.color == 0) {
                    parsed.color = parsed.type == Goal.LONG ? 0xFF7C3AED : 0xFF0EA5E9;
                }
                store.addGoal(parsed);
                if (!oldId.isEmpty()) {
                    idMap.put(oldId, parsed.id);
                }
                result.goals++;
            }
        }
        JSONArray tasks = root.optJSONArray("tasks");
        if (tasks != null) {
            for (int i = 0; i < tasks.length(); i++) {
                JSONObject o = tasks.optJSONObject(i);
                if (o == null) {
                    continue;
                }
                TaskItem parsed = TaskItem.fromJson(o);
                if (parsed.title.trim().isEmpty()) {
                    result.skipped++;
                    continue;
                }
                TaskItem existing = findSameTask(store, parsed);
                if (existing != null) {
                    idMap.put(parsed.id, existing.id);
                    result.skipped++;
                    continue;
                }
                String oldId = parsed.id;
                parsed.id = store.newId();
                if (parsed.createdAt == 0L) {
                    parsed.createdAt = System.currentTimeMillis();
                }
                store.addTask(parsed);
                if (!oldId.isEmpty()) {
                    idMap.put(oldId, parsed.id);
                }
                result.tasks++;
            }
        }
        JSONArray links = root.optJSONArray("links");
        if (links != null) {
            for (int i = 0; i < links.length(); i++) {
                JSONObject o = links.optJSONObject(i);
                if (o == null) {
                    continue;
                }
                String oldFrom = o.optString("fromId", "");
                String oldTo = o.optString("toId", "");
                String from = idMap.get(oldFrom);
                String to = idMap.get(oldTo);
                if (from == null || to == null || from.equals(to)) {
                    result.skipped++;
                    continue;
                }
                String label = o.optString("label", "关联");
                if (store.addLink(from, to, label)) {
                    result.links++;
                } else {
                    result.skipped++;
                }
            }
        }
    }

    private static Goal findSameGoal(Store store, Goal target) {
        for (Goal g : store.goals()) {
            if (g.title.equals(target.title) && g.type == target.type
                    && g.desc.equals(target.desc)
                    && Math.abs(g.target - target.target) < 1e-6
                    && Math.abs(g.current - target.current) < 1e-6
                    && g.deadline.equals(target.deadline)) {
                return g;
            }
        }
        return null;
    }

    private static TaskItem findSameTask(Store store, TaskItem target) {
        for (TaskItem t : store.tasks()) {
            if (t.title.equals(target.title) && t.quadrant == target.quadrant
                    && t.done == target.done && t.dueDate.equals(target.dueDate)
                    && t.note.equals(target.note)) {
                return t;
            }
        }
        return null;
    }

    private static void importShixu(Store store, JSONObject root, Result result) {
        Map<String, String> goalMap = new HashMap<>();
        JSONArray goals = root.optJSONArray("goals");
        if (goals != null) {
            for (int i = 0; i < goals.length(); i++) {
                JSONObject o = goals.optJSONObject(i);
                if (o == null) {
                    continue;
                }
                String name = o.optString("name", "").trim();
                if (name.isEmpty()) {
                    result.skipped++;
                    continue;
                }
                String oldId = o.optString("id", "");
                Goal existing = findGoalByTitle(store, name);
                if (existing != null) {
                    goalMap.put(oldId, existing.id);
                    result.skipped++;
                    continue;
                }
                Goal g = new Goal();
                g.id = store.newId();
                g.title = name;
                g.desc = "由「时序」导入的时间目标，可按需补充量化目标。";
                g.type = Goal.LONG;
                g.target = 1;
                g.current = 0;
                g.unit = "";
                g.deadline = "";
                g.createdAt = System.currentTimeMillis();
                int color = o.optInt("color", 0);
                g.color = color != 0 ? color : 0xFF7C3AED;
                g.weeklyTargetMinutes = Math.max(0L, o.optLong("target", 0L));
                JSONArray acts = o.optJSONArray("activities");
                if (acts != null) {
                    for (int j = 0; j < acts.length(); j++) {
                        String act = acts.optString(j, "").trim();
                        if (!act.isEmpty() && !g.activities.contains(act)) {
                            g.activities.add(act);
                        }
                    }
                }
                store.addGoal(g);
                if (!oldId.isEmpty()) {
                    goalMap.put(oldId, g.id);
                }
                result.goals++;
            }
        }

        Set<String> knownEntries = new HashSet<>();
        for (Store.Entry e : store.entries()) {
            knownEntries.add(entrySignature(e.title, e.startMs, e.durationMs, goalTitle(store, e.goalId)));
        }

        JSONArray entries = root.optJSONArray("entries");
        if (entries != null) {
            for (int i = 0; i < entries.length(); i++) {
                JSONObject o = entries.optJSONObject(i);
                if (o == null) {
                    continue;
                }
                String oldGoalId = o.optString("goalId", "");
                String newGoalId = goalMap.get(oldGoalId);
                if (newGoalId == null) {
                    result.skipped++;
                    continue;
                }
                String title = o.optString("title", "").trim();
                if (title.isEmpty()) {
                    title = "未命名记录";
                }
                long start = o.optLong("start", 0L);
                long duration = o.optLong("duration", 0L);
                if (start <= 0L || duration <= 0L) {
                    result.skipped++;
                    continue;
                }
                String sig = entrySignature(title, start, duration, goalTitle(store, newGoalId));
                if (!knownEntries.add(sig)) {
                    result.skipped++;
                    continue;
                }
                Store.Entry e = new Store.Entry();
                e.id = store.newId();
                e.title = title;
                e.goalId = newGoalId;
                e.startMs = start;
                e.durationMs = duration;
                e.note = o.optString("note", "");
                store.saveEntry(e);
                result.entries++;
            }
        }

        // 把正在进行中的计时换算成一条已保存记录，避免迁移时丢失已投入时间。
        JSONObject active = root.optJSONObject("active");
        if (active != null) {
            String oldGoalId = active.optString("goalId", "");
            String newGoalId = goalMap.get(oldGoalId);
            long now = System.currentTimeMillis();
            long elapsed = active.optLong("accumulated", 0L)
                    + (active.optBoolean("running", true)
                    ? Math.max(0L, now - active.optLong("resumedAt", now)) : 0L);
            if (newGoalId != null && elapsed >= 1000L) {
                String title = active.optString("title", "").trim();
                if (title.isEmpty()) {
                    title = "未命名记录";
                }
                long start = active.optLong("startedAt", now - elapsed);
                if (start <= 0L) {
                    start = now - elapsed;
                }
                String sig = entrySignature(title, start, elapsed, goalTitle(store, newGoalId));
                if (knownEntries.add(sig)) {
                    Store.Entry e = new Store.Entry();
                    e.id = store.newId();
                    e.title = title;
                    e.goalId = newGoalId;
                    e.startMs = start;
                    e.durationMs = elapsed;
                    e.note = "导入时自动保存的进行中计时";
                    store.saveEntry(e);
                    result.entries++;
                }
            }
        }

        JSONObject reviews = root.optJSONObject("reviews");
        if (reviews != null) {
            Iterator<String> keys = reviews.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                String value = reviews.optString(key, "");
                if (value != null && !value.trim().isEmpty()) {
                    store.saveReview(key, value);
                    result.reviews++;
                }
            }
        }
    }

    private static String entrySignature(String title, long start, long duration, String goalTitle) {
        return title + "|" + start + "|" + duration + "|" + goalTitle;
    }

    private static String goalTitle(Store store, String goalId) {
        Goal g = store.findGoal(goalId);
        return g == null ? "" : g.title;
    }

    private static Goal findGoalByTitle(Store store, String title) {
        List<Goal> matches = new ArrayList<>();
        for (Goal g : store.goals()) {
            if (g.title.equals(title)) {
                matches.add(g);
            }
        }
        return matches.isEmpty() ? null : matches.get(0);
    }
}
