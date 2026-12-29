package com.shixu.data;

/** 一条时间记录。 */
public final class Entry {

    public String id;
    public String title;
    public String goalId;
    /** 开始时间（毫秒） */
    public long start;
    /** 时长（毫秒） */
    public long duration;
    public String note = "";
}
