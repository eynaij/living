package com.shixiang.app;

import org.json.JSONException;
import org.json.JSONObject;

public final class LinkItem {
    public String id = "";
    public String fromId = "";
    public String toId = "";
    public String label = "";
    public long createdAt = 0L;

    public JSONObject toJson() throws JSONException {
        JSONObject o = new JSONObject();
        o.put("id", id);
        o.put("fromId", fromId);
        o.put("toId", toId);
        o.put("label", label);
        o.put("createdAt", createdAt);
        return o;
    }

    public static LinkItem fromJson(JSONObject o) {
        LinkItem l = new LinkItem();
        l.id = o.optString("id", "");
        l.fromId = o.optString("fromId", "");
        l.toId = o.optString("toId", "");
        l.label = o.optString("label", "关联");
        l.createdAt = o.optLong("createdAt", 0L);
        return l;
    }
}
