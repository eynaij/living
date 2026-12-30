package com.shixu.data;

import java.time.LocalDate;

/** 统计周期：日 / 周 / 月 / 年。 */
public final class Period {

    public LocalDate start;
    public LocalDate end;
    public long from;
    public long to;
    /** 展示用标题，例如「12月29日 周一」 */
    public String label;
    /** 复盘存储键，例如「D2026-12-29」 */
    public String key;
}
