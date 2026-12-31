package com.shixu.data;

/** 具体事件：记录页上看到的那一项，大类只在创建时设置。 */
public final class Event {

    public String id;
    public String name;
    /** 所属大类（目标），仅用于统计，不在记录页展示 */
    public String goalId;
    /** 重要程度，默认重要 */
    public boolean important = true;
    /** 紧急程度，默认不紧急 */
    public boolean urgent;
    /** 是否已归档，归档后不在首页与四象限出现 */
    public boolean archived;

    @Override
    public String toString() {
        return name == null ? "" : name;
    }
}
