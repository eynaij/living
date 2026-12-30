package com.shixu.data;

/** 统计柱状图上的一个格子。 */
public final class Bucket {

    public final String label;
    public final long from;
    public final long to;

    public Bucket(String label, long from, long to) {
        this.label = label;
        this.from = from;
        this.to = to;
    }
}
