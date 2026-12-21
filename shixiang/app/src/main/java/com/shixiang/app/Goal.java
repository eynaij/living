package com.shixiang.app;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public final class Goal {
    public static final int LONG = 0;
    public static final int SHORT = 1;

    public String id = "";
    public String title = "";
    public String desc = "";
    public int type = LONG;
    public double target = 1.0;
    public double current = 0.0;
    public String unit = "";
    public String deadline = "";
    public long createdAt = 0L;
    public int color = 0;
    public long weeklyTargetMinutes = 0L;
    public final List<String> activities = new ArrayList<>();
    public final List<ProgressLog> logs = new ArrayList<>();

    public boolean isDone() {
        return target > 0 && current >= target;
    }

    public double progress() {
        if (target <= 0) {
            return 0.0;
        }
        double p = current / target;
        if (p < 0) {
            p = 0;
        }
        if (p > 1) {
            p = 1;
        }
        return p;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject o = new JSONObject();
        o.put("id", id);
        o.put("title", title);
        o.put("desc", desc);
        o.put("type", type);
        o.put("target", target);
        o.put("current", current);
        o.put("unit", unit);
        o.put("deadline", deadline);
        o.put("createdAt", createdAt);
        o.put("color", color);
        o.put("weeklyTargetMinutes", weeklyTargetMinutes);
        JSONArray acts = new JSONArray();
        for (String activity : activities) {
            acts.put(activity);
        }
        o.put("activities", acts);
        JSONArray arr = new JSONArray();
        for (ProgressLog log : logs) {
            arr.put(log.toJson());
        }
        o.put("logs", arr);
        return o;
    }

    public static Goal fromJson(JSONObject o) {
        Goal g = new Goal();
        g.id = o.optString("id", "");
        g.title = o.optString("title", "");
        g.desc = o.optString("desc", "");
        g.type = o.optInt("type", LONG) == SHORT ? SHORT : LONG;
        g.target = o.optDouble("target", 1.0);
        if (Double.isNaN(g.target) || g.target <= 0) {
            g.target = 1.0;
        }
        g.current = o.optDouble("current", 0.0);
        if (Double.isNaN(g.current) || g.current < 0) {
            g.current = 0.0;
        }
        g.unit = o.optString("unit", "");
        g.deadline = o.optString("deadline", "");
        g.createdAt = o.optLong("createdAt", 0L);
        g.color = o.optInt("color", 0);
        if (g.color == 0) {
            g.color = g.type == LONG ? 0xFF7C3AED : 0xFF0EA5E9;
        }
        g.weeklyTargetMinutes = Math.max(0L, o.optLong("weeklyTargetMinutes", 0L));
        JSONArray acts = o.optJSONArray("activities");
        if (acts != null) {
            for (int i = 0; i < acts.length(); i++) {
                String item = acts.optString(i, "").trim();
                if (!item.isEmpty() && !g.activities.contains(item)) {
                    g.activities.add(item);
                }
            }
        }
        JSONArray arr = o.optJSONArray("logs");
        if (arr != null) {
            for (int i = 0; i < arr.length(); i++) {
                JSONObject lo = arr.optJSONObject(i);
                if (lo != null) {
                    g.logs.add(ProgressLog.fromJson(lo));
                }
            }
        }
        return g;
    }
}
