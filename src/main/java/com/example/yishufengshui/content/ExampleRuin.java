package com.example.yishufengshui.content;

import com.chenchen.yishu.api.RuinEntry;
import com.chenchen.yishu.fate.GanZhi.WuXing;

/**
 * 示例遗迹 —— 曲水亭。
 *
 * <p>实现 {@link RuinEntry} 并注册进 {@code YishuRegistries.RUIN} 后，
 * 遗迹体系会按 {@link #group()} 把它编入对应维度组，用种子算出确定坐标，
 * 可被 {@code /yishu ruins qushui_pavilion} 查到。
 *
 * <p>{@link #group()} 必须是小写组名：{@code "overworld"} / {@code "nether"} /
 * {@code "end"}。这里放在主世界，以水属性为主属性，不要求当日卦象。
 */
public final class ExampleRuin implements RuinEntry {

    public static final ExampleRuin INSTANCE = new ExampleRuin();

    private ExampleRuin() {
    }

    @Override
    public String key() {
        return "qushui_pavilion";
    }

    @Override
    public String zh() {
        return "曲水亭";
    }

    @Override
    public String group() {
        return "overworld";
    }

    @Override
    public String mechanism() {
        return "以水属性之物引曲水入亭，水到渠成";
    }

    @Override
    public WuXing catalyst() {
        return WuXing.SHUI;
    }

    @Override
    public String rewardZh() {
        return "获得曲水亭文房器物";
    }

    @Override
    public boolean requiresDayHexagram() {
        return false;
    }
}
