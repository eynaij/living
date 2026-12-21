package com.shixu;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/** 本地数据中心：目标、事情、记录、进行中的计时和周期复盘。 */
final class Store {
    static final class Goal {
        String id;
        String name;
        int color;
        long weeklyTargetMinutes;
        ArrayList<String> activities = new ArrayList<>();

        Goal copy() {
            Goal g = new Goal();
            g.id = id;
            g.name = name;
            g.color = color;
            g.weeklyTargetMinutes = weeklyTargetMinutes;
            g.activities = new ArrayList<>(activities);
            return g;
        }
    }

    static final class Entry {
        String id;
        String title;
        String goalId;
        long startMs;
        long durationMs;
        String note = "";
    }

    static final class Active {
        String title;
        String goalId;
        long startedAt;
        long accumulatedMs;
        long resumedAt;
        boolean running;

        long elapsed(long now) {
            return accumulatedMs + (running ? Math.max(0, now - resumedAt) : 0);
        }
    }

    static final class ActivityTotal {
        String name;
        long durationMs;
        ActivityTotal(String name, long durationMs) {
            this.name = name;
            this.durationMs = durationMs;
        }
    }

    private static final String PREFS = "shixu_local_data";
    private static Store instance;
    private final SharedPreferences preferences;
    private JSONObject root;

    static synchronized Store get(Context context) {
        if (instance == null) instance = new Store(context.getApplicationContext());
        return instance;
    }

    private Store(Context context) {
        preferences = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        try {
            root = new JSONObject(preferences.getString("data", "{}"));
        } catch (JSONException e) {
            root = new JSONObject();
        }
        if (!root.has("goals")) seed();
    }

    private void seed() {
        try {
            root = new JSONObject();
            root.put("goals", new JSONArray());
            root.put("entries", new JSONArray());
            root.put("reviews", new JSONObject());
            saveGoalInternal(goal("growth", "自我成长", "#6C5CE7", 420,
                    "阅读学习", "课程精进", "复盘思考"));
            saveGoalInternal(goal("career", "事业突破", "#2D9CDB", 2100,
                    "深度工作", "项目推进", "沟通协作"));
            saveGoalInternal(goal("health", "健康活力", "#20B486", 300,
                    "运动锻炼", "规律作息", "健康饮食"));
            saveGoalInternal(goal("relationship", "关系陪伴", "#F2994A", 420,
                    "家人陪伴", "朋友相聚", "亲密关系"));
            saveGoalInternal(goal("life", "生活美学", "#E56B6F", 180,
                    "整理居所", "兴趣创作", "放松娱乐"));
            save();
        } catch (JSONException ignored) {
        }
    }

    private Goal goal(String id, String name, String color, long target, String... activities) {
        Goal g = new Goal();
        g.id = id;
        g.name = name;
        g.color = Color.parseColor(color);
        g.weeklyTargetMinutes = target;
        Collections.addAll(g.activities, activities);
        return g;
    }

    synchronized List<Goal> goals() {
        ArrayList<Goal> result = new ArrayList<>();
        JSONArray array = root.optJSONArray("goals");
        if (array == null) return result;
        for (int i = 0; i < array.length(); i++) {
            JSONObject o = array.optJSONObject(i);
            if (o == null) continue;
            Goal g = new Goal();
            g.id = o.optString("id");
            g.name = o.optString("name");
            g.color = o.optInt("color", Color.parseColor("#176B5B"));
            g.weeklyTargetMinutes = o.optLong("target", 0);
            JSONArray activities = o.optJSONArray("activities");
            if (activities != null) {
                for (int j = 0; j < activities.length(); j++) {
                    String name = activities.optString(j).trim();
                    if (!name.isEmpty()) g.activities.add(name);
                }
            }
            result.add(g);
        }
        return result;
    }

    synchronized Goal goalById(String id) {
        for (Goal g : goals()) if (g.id.equals(id)) return g;
        return null;
    }

    synchronized void saveGoal(Goal goal) {
        saveGoalInternal(goal);
        save();
    }

    private void saveGoalInternal(Goal goal) {
        try {
            JSONArray array = root.optJSONArray("goals");
            if (array == null) {
                array = new JSONArray();
                root.put("goals", array);
            }
            JSONObject value = new JSONObject();
            value.put("id", goal.id);
            value.put("name", goal.name);
            value.put("color", goal.color);
            value.put("target", goal.weeklyTargetMinutes);
            value.put("activities", new JSONArray(goal.activities));
            for (int i = 0; i < array.length(); i++) {
                JSONObject old = array.optJSONObject(i);
                if (old != null && goal.id.equals(old.optString("id"))) {
                    array.put(i, value);
                    return;
                }
            }
            array.put(value);
        } catch (JSONException ignored) {
        }
    }

    synchronized boolean deleteGoal(String id) {
        if (hasEntries(id)) return false;
        Active active = active();
        if (active != null && id.equals(active.goalId)) return false;
        JSONArray old = root.optJSONArray("goals");
        if (old == null) return true;
        JSONArray next = new JSONArray();
        for (int i = 0; i < old.length(); i++) {
            JSONObject value = old.optJSONObject(i);
            if (value != null && id.equals(value.optString("id"))) continue;
            next.put(value);
        }
        try {
            root.put("goals", next);
            save();
            return true;
        } catch (JSONException e) {
            return false;
        }
    }

    synchronized boolean hasEntries(String goalId) {
        for (Entry entry : entries()) if (goalId.equals(entry.goalId)) return true;
        return false;
    }

    synchronized List<Entry> entries() {
        ArrayList<Entry> result = new ArrayList<>();
        JSONArray array = root.optJSONArray("entries");
        if (array == null) return result;
        for (int i = 0; i < array.length(); i++) {
            JSONObject o = array.optJSONObject(i);
            if (o == null) continue;
            Entry e = new Entry();
            e.id = o.optString("id");
            e.title = o.optString("title");
            e.goalId = o.optString("goalId");
            e.startMs = o.optLong("start");
            e.durationMs = o.optLong("duration");
            e.note = o.optString("note", "");
            result.add(e);
        }
        Collections.sort(result, (a, b) -> Long.compare(b.startMs, a.startMs));
        return result;
    }

    synchronized List<Entry> entries(long startMs, long endMs) {
        ArrayList<Entry> result = new ArrayList<>();
        for (Entry e : entries()) {
            if (e.startMs >= startMs && e.startMs < endMs) result.add(e);
        }
        return result;
    }

    synchronized void saveEntry(Entry entry) {
        try {
            if (entry.id == null || entry.id.isEmpty()) entry.id = UUID.randomUUID().toString();
            JSONArray array = root.optJSONArray("entries");
            if (array == null) {
                array = new JSONArray();
                root.put("entries", array);
            }
            JSONObject value = new JSONObject();
            value.put("id", entry.id);
            value.put("title", entry.title);
            value.put("goalId", entry.goalId);
            value.put("start", entry.startMs);
            value.put("duration", entry.durationMs);
            value.put("note", entry.note == null ? "" : entry.note);
            for (int i = 0; i < array.length(); i++) {
                JSONObject old = array.optJSONObject(i);
                if (old != null && entry.id.equals(old.optString("id"))) {
                    array.put(i, value);
                    save();
                    return;
                }
            }
            array.put(value);
            save();
        } catch (JSONException ignored) {
        }
    }

    synchronized void deleteEntry(String id) {
        JSONArray old = root.optJSONArray("entries");
        if (old == null) return;
        JSONArray next = new JSONArray();
        for (int i = 0; i < old.length(); i++) {
            JSONObject value = old.optJSONObject(i);
            if (value != null && id.equals(value.optString("id"))) continue;
            next.put(value);
        }
        try {
            root.put("entries", next);
            save();
        } catch (JSONException ignored) {
        }
    }

    static long overlap(Entry entry, long startMs, long endMs) {
        long entryEnd = entry.startMs + Math.max(0, entry.durationMs);
        return Math.max(0, Math.min(endMs, entryEnd) - Math.max(startMs, entry.startMs));
    }

    synchronized long total(long startMs, long endMs) {
        long total = 0;
        for (Entry e : entries()) total += overlap(e, startMs, endMs);
        return total;
    }

    synchronized long totalForGoal(String goalId, long startMs, long endMs) {
        long total = 0;
        for (Entry e : entries()) {
            if (goalId.equals(e.goalId)) total += overlap(e, startMs, endMs);
        }
        return total;
    }

    synchronized int activeDays(long startMs, long endMs) {
        HashSet<String> days = new HashSet<>();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        for (Entry e : entries(startMs, endMs)) days.add(format.format(new Date(e.startMs)));
        return days.size();
    }

    synchronized List<ActivityTotal> activityTotals(String goalId, long startMs, long endMs) {
        LinkedHashMap<String, Long> totals = new LinkedHashMap<>();
        Goal goal = goalById(goalId);
        if (goal != null) for (String activity : goal.activities) totals.put(activity, 0L);
        for (Entry e : entries()) {
            if (!goalId.equals(e.goalId)) continue;
            long duration = overlap(e, startMs, endMs);
            Long old = totals.get(e.title);
            totals.put(e.title, (old == null ? 0 : old) + duration);
        }
        ArrayList<ActivityTotal> result = new ArrayList<>();
        for (Map.Entry<String, Long> item : totals.entrySet()) {
            result.add(new ActivityTotal(item.getKey(), item.getValue()));
        }
        Collections.sort(result, (a, b) -> Long.compare(b.durationMs, a.durationMs));
        return result;
    }

    synchronized List<String> activityNames(String goalId) {
        ArrayList<String> names = new ArrayList<>();
        Goal goal = goalById(goalId);
        if (goal != null) for (String name : goal.activities) if (!names.contains(name)) names.add(name);
        for (Entry e : entries()) {
            if (goalId.equals(e.goalId) && !names.contains(e.title)) names.add(e.title);
        }
        return names;
    }

    synchronized Active active() {
        JSONObject o = root.optJSONObject("active");
        if (o == null) return null;
        Active active = new Active();
        active.title = o.optString("title");
        active.goalId = o.optString("goalId");
        active.startedAt = o.optLong("startedAt");
        active.accumulatedMs = o.optLong("accumulated");
        active.resumedAt = o.optLong("resumedAt");
        active.running = o.optBoolean("running", true);
        return active;
    }

    synchronized void saveActive(Active active) {
        try {
            if (active == null) {
                root.remove("active");
            } else {
                JSONObject o = new JSONObject();
                o.put("title", active.title);
                o.put("goalId", active.goalId);
                o.put("startedAt", active.startedAt);
                o.put("accumulated", active.accumulatedMs);
                o.put("resumedAt", active.resumedAt);
                o.put("running", active.running);
                root.put("active", o);
            }
            save();
        } catch (JSONException ignored) {
        }
    }

    synchronized String review(String key) {
        return root.optJSONObject("reviews") == null ? "" : root.optJSONObject("reviews").optString(key, "");
    }

    synchronized void saveReview(String key, String value) {
        try {
            JSONObject reviews = root.optJSONObject("reviews");
            if (reviews == null) reviews = new JSONObject();
            reviews.put(key, value == null ? "" : value);
            root.put("reviews", reviews);
            save();
        } catch (JSONException ignored) {
        }
    }

    synchronized String exportData() {
        return root.toString();
    }

    private void save() {
        preferences.edit().putString("data", root.toString()).apply();
    }
}
