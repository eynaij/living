package com.shixiang.app;

import org.json.JSONException;
import org.json.JSONObject;

public final class TaskItem {
    public String id = "";
    public String title = "";
    public String note = "";
    public int quadrant = 0;
    public boolean done = false;
    public String dueDate = "";
    public long createdAt = 0L;
    public long completedAt = 0L;

    public JSONObject toJson() throws JSONException {
        JSONObject o = new JSONObject();
        o.put("id", id);
        o.put("title", title);
        o.put("note", note);
        o.put("quadrant", quadrant);
        o.put("done", done);
        o.put("dueDate", dueDate);
        o.put("createdAt", createdAt);
        o.put("completedAt", completedAt);
        return o;
    }

    public static TaskItem fromJson(JSONObject o) {
        TaskItem t = new TaskItem();
        t.id = o.optString("id", "");
        t.title = o.optString("title", "");
        t.note = o.optString("note", "");
        t.quadrant = o.optInt("quadrant", 0);
        if (t.quadrant < 0 || t.quadrant > 3) {
            t.quadrant = 0;
        }
        t.done = o.optBoolean("done", false);
        t.dueDate = o.optString("dueDate", "");
        t.createdAt = o.optLong("createdAt", 0L);
        t.completedAt = o.optLong("completedAt", 0L);
        return t;
    }
}
