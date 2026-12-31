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
import java.util.List;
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
        if (!data.has("goals")) {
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
        migrateSession();
    }

    /** 1.1 里只有一个进行中的计时，升级为多计时列表。 */
    private void migrateSession() {
        JSONObject legacy = data.optJSONObject("active");
        if (legacy == null) {
            return;
        }
        try {
            JSONArray array = new JSONArray();
            JSONObject json = new JSONObject();
            json.put("eventId", "");
            json.put("title", legacy.optString("title"));
            json.put("goalId", legacy.optString("goalId"));
            json.put("startedAt", legacy.optLong("startedAt"));
            json.put("accumulated", legacy.optLong("accumulated"));
            json.put("resumedAt", legacy.optLong("resumedAt"));
            json.put("running", legacy.optBoolean("running", true));
            array.put(json);
            data.put("sessions", array);
            data.remove("active");
        } catch (JSONException ignored) {
        }
        save();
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

    public synchronized ArrayList<Session> sessions() {
        ArrayList<Session> list = new ArrayList<>();
        JSONArray array = data.optJSONArray("sessions");
        if (array == null) {
            return list;
        }
        for (int i = 0; i < array.length(); i++) {
            JSONObject json = array.optJSONObject(i);
            if (json == null) {
                continue;
            }
            Session session = new Session();
            session.eventId = json.optString("eventId");
            session.title = json.optString("title");
            session.goalId = json.optString("goalId");
            session.startedAt = json.optLong("startedAt");
            session.accumulated = json.optLong("accumulated");
            session.resumedAt = json.optLong("resumedAt");
            session.running = json.optBoolean("running", true);
            list.add(session);
        }
        return list;
    }

    public synchronized Session sessionFor(String eventId) {
        for (Session session : sessions()) {
            if (eventId != null && eventId.equals(session.eventId)) {
                return session;
            }
        }
        return null;
    }

    public synchronized void saveSessions(List<Session> sessions) {
        try {
            JSONArray array = new JSONArray();
            for (Session session : sessions) {
                JSONObject json = new JSONObject();
                json.put("eventId", session.eventId);
                json.put("title", session.title);
                json.put("goalId", session.goalId);
                json.put("startedAt", session.startedAt);
                json.put("accumulated", session.accumulated);
                json.put("resumedAt", session.resumedAt);
                json.put("running", session.running);
                array.put(json);
            }
            data.put("sessions", array);
        } catch (JSONException ignored) {
        }
        save();
    }

    public synchronized void removeSession(String eventId) {
        ArrayList<Session> kept = new ArrayList<>();
        for (Session session : sessions()) {
            if (!session.eventId.equals(eventId)) {
                kept.add(session);
            }
        }
        saveSessions(kept);
    }

    /** 记录页展示的具体事件，首次使用时从旧版预设事情迁移。 */
    public synchronized ArrayList<Event> events() {
        ArrayList<Event> list = new ArrayList<>();
        JSONArray array = data.optJSONArray("events");
        if (array == null) {
            array = seedEvents();
        }
        for (int i = 0; i < array.length(); i++) {
            JSONObject json = array.optJSONObject(i);
            if (json == null) {
                continue;
            }
            Event event = new Event();
            event.id = json.optString("id");
            event.name = json.optString("name");
            event.goalId = json.optString("goalId");
            event.important = json.optBoolean("important", true);
            event.urgent = json.optBoolean("urgent", false);
            event.archived = json.optBoolean("archived", false);
            list.add(event);
        }
        return list;
    }

    private JSONArray seedEvents() {
        JSONArray array = new JSONArray();
        try {
            for (Goal goal : goals()) {
                for (String name : goal.activities) {
                    JSONObject json = new JSONObject();
                    json.put("id", UUID.randomUUID().toString());
                    json.put("name", name);
                    json.put("goalId", goal.id);
                    json.put("important", true);
                    json.put("urgent", false);
                    array.put(json);
                }
            }
            data.put("events", array);
        } catch (JSONException ignored) {
        }
        save();
        return array;
    }

    public synchronized ArrayList<Event> eventsFor(String goalId) {
        ArrayList<Event> list = new ArrayList<>();
        for (Event event : events()) {
            if (goalId.equals(event.goalId)) {
                list.add(event);
            }
        }
        return list;
    }

    public synchronized Event event(String id) {
        for (Event event : events()) {
            if (event.id.equals(id)) {
                return event;
            }
        }
        return null;
    }

    public synchronized void saveEvent(Event event) {
        try {
            JSONArray array = data.optJSONArray("events");
            if (array == null) {
                array = new JSONArray();
                data.put("events", array);
            }
            JSONObject json = new JSONObject();
            json.put("id", event.id);
            json.put("name", event.name);
            json.put("goalId", event.goalId);
            json.put("important", event.important);
            json.put("urgent", event.urgent);
            json.put("archived", event.archived);
            for (int i = 0; i < array.length(); i++) {
                JSONObject item = array.optJSONObject(i);
                if (item != null && event.id.equals(item.optString("id"))) {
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

    /** 删除事件，同时丢弃它正在进行的计时；历史记录保留。 */
    public synchronized void deleteEvent(String id) {
        try {
            JSONArray array = data.optJSONArray("events");
            if (array != null) {
                JSONArray kept = new JSONArray();
                for (int i = 0; i < array.length(); i++) {
                    JSONObject item = array.optJSONObject(i);
                    if (item == null || !id.equals(item.optString("id"))) {
                        kept.put(item);
                    }
                }
                data.put("events", kept);
            }
        } catch (JSONException ignored) {
        }
        removeSession(id);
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
            goal.archived = json.optBoolean("archived", false);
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

    /** 删除目标：其下事件与计时一并移除，历史记录保留但不再计入大类统计。 */
    public synchronized boolean deleteGoal(String id) {
        JSONArray array = data.optJSONArray("goals");
        if (array == null) {
            return false;
        }
        boolean removed = false;
        try {
            JSONArray kept = new JSONArray();
            for (int i = 0; i < array.length(); i++) {
                JSONObject item = array.optJSONObject(i);
                if (item != null && id.equals(item.optString("id"))) {
                    removed = true;
                    continue;
                }
                kept.put(item);
            }
            data.put("goals", kept);
        } catch (JSONException ignored) {
        }
        if (!removed) {
            return false;
        }
        JSONArray events = data.optJSONArray("events");
        if (events != null) {
            try {
                JSONArray keptEvents = new JSONArray();
                for (int i = 0; i < events.length(); i++) {
                    JSONObject item = events.optJSONObject(i);
                    if (item != null && id.equals(item.optString("goalId"))) {
                        continue;
                    }
                    keptEvents.put(item);
                }
                data.put("events", keptEvents);
            } catch (JSONException ignored) {
            }
        }
        ArrayList<Session> list = sessions();
        boolean changed = false;
        for (int i = list.size() - 1; i >= 0; i--) {
            if (id.equals(list.get(i).goalId)) {
                list.remove(i);
                changed = true;
            }
        }
        if (changed) {
            saveSessions(list);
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
            json.put("archived", goal.archived);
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
        for (Event event : eventsFor(goalId)) {
            map.put(event.name, 0L);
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

    /** 未归档的事件。 */
    public synchronized ArrayList<Event> activeEvents() {
        ArrayList<Event> list = new ArrayList<>();
        for (Event event : events()) {
            if (!event.archived) {
                list.add(event);
            }
        }
        return list;
    }

    /** 未归档的大类。 */
    public synchronized ArrayList<Goal> activeGoals() {
        ArrayList<Goal> list = new ArrayList<>();
        for (Goal goal : goals()) {
            if (!goal.archived) {
                list.add(goal);
            }
        }
        return list;
    }

    public synchronized String exportJson() {
        return data.toString();
    }

    private void save() {
        prefs.edit().putString("data", data.toString()).apply();
    }
}
