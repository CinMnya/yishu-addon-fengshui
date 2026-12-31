package com.example.yishufengshui.content;

import com.chenchen.yishu.api.AlmanacEntry;

/**
 * 示例宜忌 —— 读书习字。
 *
 * <p>实现 {@link AlmanacEntry} 并注册进 {@code YishuRegistries.ALMANAC}，
 * 就会进入每日黄历的候选池，与内置条目平权。
 *
 * <p>这里注册成一对：{@link #STUDY}（宜）与 {@link #STUDY_FORBID}（忌），
 * key 分别是 {@code study} 与 {@code study_forbid}。本体用
 * {@code isTaboo(almanac, "study")} 查「今日是否忌读书习字」时，认的就是
 * {@code study_forbid} 这个命名约定。
 */
public final class ExampleAlmanac implements AlmanacEntry {

    /** 宜 读书习字。 */
    public static final ExampleAlmanac STUDY = new ExampleAlmanac("study", "读书习字", true, 7);

    /** 忌 读书习字。 */
    public static final ExampleAlmanac STUDY_FORBID =
            new ExampleAlmanac("study_forbid", "读书习字", false, 6);

    private final String key;
    private final String zh;
    private final boolean favorable;
    private final int magnitude;

    private ExampleAlmanac(String key, String zh, boolean favorable, int magnitude) {
        this.key = key;
        this.zh = zh;
        this.favorable = favorable;
        this.magnitude = magnitude;
    }

    @Override
    public String key() {
        return this.key;
    }

    @Override
    public String zh() {
        return this.zh;
    }

    @Override
    public boolean favorable() {
        return this.favorable;
    }

    @Override
    public int magnitude() {
        return this.magnitude;
    }
}
