package com.shixiang.app;

import org.json.JSONException;
import org.json.JSONObject;

public final class ProgressLog {
    public String id = "";
    public double delta = 0.0;
    public double after = 0.0;
    public String note = "";
    public long time = 0L;

    public JSONObject toJson() throws JSONException {
        JSONObject o = new JSONObject();
        o.put("id", id);
        o.put("delta", delta);
        o.put("after", after);
        o.put("note", note);
        o.put("time", time);
        return o;
    }

    public static ProgressLog fromJson(JSONObject o) {
        ProgressLog l = new ProgressLog();
        l.id = o.optString("id", "");
        l.delta = o.optDouble("delta", 0.0);
        l.after = o.optDouble("after", 0.0);
        l.note = o.optString("note", "");
        l.time = o.optLong("time", 0L);
        return l;
    }
}
