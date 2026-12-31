package com.example.yishufengshui.content;

import com.chenchen.yishu.api.DreamEntry;

/**
 * 示例梦境 —— 鲤跃龙门。
 *
 * <p>实现 {@link DreamEntry} 并注册进 {@code YishuRegistries.DREAM}，
 * 就进入每日梦象池。吉梦由机制层自动兑现（晨起回血、幸运、小功德），
 * 这里只声明梦象、解语与吉凶，不写效果代码。
 */
public final class ExampleDream implements DreamEntry {

    public static final ExampleDream INSTANCE = new ExampleDream();

    private ExampleDream() {
    }

    @Override
    public String sign() {
        return "梦见鲤跃龙门，水声拍岸";
    }

    @Override
    public String explain() {
        return "文气贯顶，近日读书习字事半功倍。";
    }

    @Override
    public boolean lucky() {
        return true;
    }

    @Override
    public boolean ominous() {
        return false;
    }
}
