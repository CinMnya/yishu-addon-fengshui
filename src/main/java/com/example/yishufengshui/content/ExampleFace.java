package com.example.yishufengshui.content;

import com.chenchen.yishu.api.FaceEntry;

/**
 * 示例面相 —— 书卷相。
 *
 * <p>实现 {@link FaceEntry} 并注册进 {@code YishuRegistries.FACE}，就进入
 * 村民面相池。{@link #luck()} 为 2：达到「贵人」线，潜行照镜可为该村民
 * 传名招募（走原版好感度通道）。
 */
public final class ExampleFace implements FaceEntry {

    public static final ExampleFace INSTANCE = new ExampleFace();

    private ExampleFace() {
    }

    @Override
    public String zh() {
        return "书卷相";
    }

    @Override
    public String desc() {
        return "眉目清朗，袖有墨香。此人是乡里读书种子，与其相交，学问上肯倾囊。";
    }

    @Override
    public int luck() {
        return 2;
    }
}
