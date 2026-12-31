package com.shixu.data;

/** 正在进行（或已暂停）的一次计时。 */
public final class Session {

    public String eventId;
    public String title;
    public String goalId;
    public long startedAt;
    /** 暂停前已累计的时长 */
    public long accumulated;
    /** 最近一次继续计时的时间点 */
    public long resumedAt;
    public boolean running;

    public long elapsed(long now) {
        return accumulated + (running ? Math.max(0L, now - resumedAt) : 0L);
    }
}
