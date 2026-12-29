package com.shixu.data;

/** 某个预设事情在周期内的投入。 */
public final class ActivitySum {

    public final String name;
    public final long millis;

    public ActivitySum(String name, long millis) {
        this.name = name;
        this.millis = millis;
    }
}
