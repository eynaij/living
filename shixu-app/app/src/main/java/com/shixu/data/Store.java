package com.shixu.data;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/** 本地数据仓库：SharedPreferences 中保存一份 JSON。 */
public final class Store {

    private static final String PREFS = "shixu_local_data";

    private static Store instance;

    private final SharedPreferences prefs;
    private final JSONObject data;

    public static synchronized Store get(Context context) {
        if (instance == null) {
            instance = new Store(context.getApplicationContext());
        }
        return instance;
    }

    private Store(Context context) {
        prefs = context.getSharedPreferences(PREFS, 0);
        JSONObject parsed;
        try {
            parsed = new JSONObject(prefs.getString("data", "{}"));
        } catch (JSONException e) {
            parsed = new JSONObject();
        }
        data = parsed;
        if (data.has("goals")) {
            return;
        }
        try {
            data.put("goals", new JSONArray());
            data.put("entries", new JSONArray());
            data.put("reviews", new JSONObject());
        } catch (JSONException ignored) {
        }
        saveGoal(seed("growth", "自我成长", "#6C5CE7", 420L, "阅读学习", "课程精进", "复盘思考"));
        saveGoal(seed("career", "事业突破", "#2D9CDB", 2100L, "深度工作", "项目推进", "沟通协作"));
        saveGoal(seed("health", "健康活力", "#20B486", 300L, "运动锻炼", "规律作息", "健康饮食"));
        saveGoal(seed("relationship", "关系陪伴", "#F2994A", 420L, "家人陪伴", "朋友相聚", "亲密关系"));
        saveGoal(seed("life", "生活美学", "#E56B6F", 180L, "整理居所", "兴趣创作", "放松娱乐"));
    }

    private static Goal seed(String id, String name, String color, long weeklyTarget, String... activities) {
        Goal goal = new Goal();
        goal.id = id;
        goal.name = name;
        goal.color = Color.parseColor(color);
        goal.weeklyTarget = weeklyTarget;
        Collections.addAll(goal.activities, activities);
        return goal;
    }

    /** 一条记录落在 [from, to) 内的时长。 */
    public static long overlap(Entry entry, long from, long to) {
        long start = Math.max(from, entry.start);
        long end = Math.min(to, entry.start + Math.max(0L, entry.duration));
        return Math.max(0L, end - start);
    }

    public synchronized Session session() {
        JSONObject json = data.optJSONObject("active");
        if (json == null) {
            return null;
        }
        Session session = new Session();
        session.title = json.optString("title");
        session.goalId = json.optString("goalId");
        session.startedAt = json.optLong("startedAt");
        session.accumulated = json.optLong("accumulated");
        session.resumedAt = json.optLong("resumedAt");
        session.running = json.optBoolean("running", true);
        return session;
    }

    public synchronized void setSession(Session session) {
        try {
            if (session == null) {
                data.remove("active");
            } else {
                JSONObject json = new JSONObject();
                json.put("title", session.title);
                json.put("goalId", session.goalId);
                json.put("startedAt", session.startedAt);
                json.put("accumulated", session.accumulated);
                json.put("resumedAt", session.resumedAt);
                json.put("running", session.running);
                data.put("active", json);
            }
        } catch (JSONException ignored) {
        }
        save();
    }

    /** 全部记录，按开始时间倒序。 */
    public synchronized ArrayList<Entry> entries() {
        ArrayList<Entry> list = new ArrayList<>();
        JSONArray array = data.optJSONArray("entries");
        if (array == null) {
            return list;
        }
        for (int i = 0; i < array.length(); i++) {
            JSONObject json = array.optJSONObject(i);
            if (json == null) {
                continue;
            }
            Entry entry = new Entry();
            entry.id = json.optString("id");
            entry.title = json.optString("title");
            entry.goalId = json.optString("goalId");
            entry.start = json.optLong("start");
            entry.duration = json.optLong("duration");
            entry.note = json.optString("note", "");
            list.add(entry);
        }
        Collections.sort(list, (left, right) -> Long.compare(right.start, left.start));
        return list;
    }

    public synchronized ArrayList<Entry> entries(long from, long to) {
        ArrayList<Entry> list = new ArrayList<>();
        for (Entry entry : entries()) {
            if (entry.start >= from && entry.start < to) {
                list.add(entry);
            }
        }
        return list;
    }

    public synchronized ArrayList<Goal> goals() {
        ArrayList<Goal> list = new ArrayList<>();
        JSONArray array = data.optJSONArray("goals");
        if (array == null) {
            return list;
        }
        for (int i = 0; i < array.length(); i++) {
            JSONObject json = array.optJSONObject(i);
            if (json == null) {
                continue;
            }
            Goal goal = new Goal();
            goal.id = json.optString("id");
            goal.name = json.optString("name");
            goal.color = json.optInt("color", Color.parseColor("#176B5B"));
            goal.weeklyTarget = json.optLong("target", 0L);
            JSONArray activities = json.optJSONArray("activities");
            if (activities != null) {
                for (int j = 0; j < activities.length(); j++) {
                    String name = activities.optString(j).trim();
                    if (!name.isEmpty()) {
                        goal.activities.add(name);
                    }
                }
            }
            list.add(goal);
        }
        return list;
    }

    public synchronized Goal goal(String id) {
        for (Goal goal : goals()) {
            if (goal.id.equals(id)) {
                return goal;
            }
        }
        return null;
    }

    public synchronized boolean hasEntries(String goalId) {
        for (Entry entry : entries()) {
            if (goalId.equals(entry.goalId)) {
                return true;
            }
        }
        return false;
    }

    public synchronized void upsertEntry(Entry entry) {
        if (entry.id == null || entry.id.isEmpty()) {
            entry.id = UUID.randomUUID().toString();
        }
        try {
            JSONArray array = data.optJSONArray("entries");
            if (array == null) {
                array = new JSONArray();
                data.put("entries", array);
            }
            JSONObject json = new JSONObject();
            json.put("id", entry.id);
            json.put("title", entry.title);
            json.put("goalId", entry.goalId);
            json.put("start", entry.start);
            json.put("duration", entry.duration);
            json.put("note", entry.note == null ? "" : entry.note);
            for (int i = 0; i < array.length(); i++) {
                JSONObject item = array.optJSONObject(i);
                if (item != null && entry.id.equals(item.optString("id"))) {
                    array.put(i, json);
                    save();
                    return;
                }
            }
            array.put(json);
        } catch (JSONException ignored) {
        }
        save();
    }

    public synchronized void deleteEntry(String id) {
        JSONArray array = data.optJSONArray("entries");
        if (array == null) {
            return;
        }
        try {
            JSONArray kept = new JSONArray();
            for (int i = 0; i < array.length(); i++) {
                JSONObject item = array.optJSONObject(i);
                if (item == null || !id.equals(item.optString("id"))) {
                    kept.put(item);
                }
            }
            data.put("entries", kept);
        } catch (JSONException ignored) {
        }
        save();
    }

    /** 目标被记录占用时不允许删除，返回是否删除成功。 */
    public synchronized boolean deleteGoal(String id) {
        if (hasEntries(id)) {
            return false;
        }
        Session session = session();
        if (session != null && id.equals(session.goalId)) {
            return false;
        }
        JSONArray array = data.optJSONArray("goals");
        if (array == null) {
            return false;
        }
        try {
            JSONArray kept = new JSONArray();
            for (int i = 0; i < array.length(); i++) {
                JSONObject item = array.optJSONObject(i);
                if (item == null || !id.equals(item.optString("id"))) {
                    kept.put(item);
                }
            }
            data.put("goals", kept);
        } catch (JSONException ignored) {
        }
        save();
        return true;
    }

    public synchronized void saveGoal(Goal goal) {
        try {
            JSONArray array = data.optJSONArray("goals");
            if (array == null) {
                array = new JSONArray();
                data.put("goals", array);
            }
            JSONObject json = new JSONObject();
            json.put("id", goal.id);
            json.put("name", goal.name);
            json.put("color", goal.color);
            json.put("target", goal.weeklyTarget);
            json.put("activities", new JSONArray(goal.activities));
            for (int i = 0; i < array.length(); i++) {
                JSONObject item = array.optJSONObject(i);
                if (item != null && goal.id.equals(item.optString("id"))) {
                    array.put(i, json);
                    save();
                    return;
                }
            }
            array.put(json);
        } catch (JSONException ignored) {
        }
        save();
    }

    public synchronized long total(long from, long to) {
        long sum = 0L;
        for (Entry entry : entries()) {
            sum += overlap(entry, from, to);
        }
        return sum;
    }

    public synchronized long totalFor(String goalId, long from, long to) {
        long sum = 0L;
        for (Entry entry : entries()) {
            if (goalId.equals(entry.goalId)) {
                sum += overlap(entry, from, to);
            }
        }
        return sum;
    }

    /** 目标下每个预设事情的投入，按时长倒序。 */
    public synchronized ArrayList<ActivitySum> activities(String goalId, long from, long to) {
        LinkedHashMap<String, Long> map = new LinkedHashMap<>();
        Goal goal = goal(goalId);
        if (goal != null) {
            for (String name : goal.activities) {
                map.put(name, 0L);
            }
        }
        for (Entry entry : entries()) {
            if (!goalId.equals(entry.goalId)) {
                continue;
            }
            long millis = overlap(entry, from, to);
            Long previous = map.get(entry.title);
            map.put(entry.title, (previous == null ? 0L : previous) + millis);
        }
        ArrayList<ActivitySum> list = new ArrayList<>();
        for (Map.Entry<String, Long> item : map.entrySet()) {
            list.add(new ActivitySum(item.getKey(), item.getValue()));
        }
        Collections.sort(list, (left, right) -> Long.compare(right.millis, left.millis));
        return list;
    }

    public synchronized String review(String key) {
        JSONObject reviews = data.optJSONObject("reviews");
        return reviews == null ? "" : reviews.optString(key, "");
    }

    public synchronized void setReview(String key, String text) {
        try {
            JSONObject reviews = data.optJSONObject("reviews");
            if (reviews == null) {
                reviews = new JSONObject();
                data.put("reviews", reviews);
            }
            reviews.put(key, text == null ? "" : text);
        } catch (JSONException ignored) {
        }
        save();
    }

    public synchronized String exportJson() {
        return data.toString();
    }

    private void save() {
        prefs.edit().putString("data", data.toString()).apply();
    }
}
