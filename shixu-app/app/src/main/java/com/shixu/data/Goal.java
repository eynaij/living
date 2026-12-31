package com.shixu.data;

import java.util.ArrayList;

/** 目标：一个方向，以及它下面的预设事情。 */
public final class Goal {

    public String id;
    public String name;
    public int color;
    /** 每周目标时长（分钟） */
    public long weeklyTarget;
    public final ArrayList<String> activities = new ArrayList<>();
    /** 是否已归档，归档后不在首页与四象限出现 */
    public boolean archived;
}
