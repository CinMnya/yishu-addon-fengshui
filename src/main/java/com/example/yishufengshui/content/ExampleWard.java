package com.example.yishufengshui.content;

import com.chenchen.yishu.api.WardEntry;
import net.minecraft.world.level.block.Block;

/**
 * 示例镇物 —— 化煞铜镜。
 *
 * <p>实现 {@link WardEntry} 后注册进 {@code YishuRegistries.WARD}：
 * <ul>
 *   <li>{@link #block()} 指向自定义方块 {@link FengshuiContent#BRONZE_MIRROR}，
 *       玩家放置该方块时镇物系统会自动把坐标记入清单；</li>
 *   <li>{@link #neutralizes()} 为 {@code true}，风水评级查询附近镇物时会计入它，
 *       把凶地抬升一档（与内置化煞碑同一条通道，按 {@link #radius()} 判定距离）；</li>
 *   <li>{@link #radius()} 取 8 格，比内置化煞碑的 16 格小，作为轻量镇物。</li>
 * </ul>
 */
public final class ExampleWard implements WardEntry {

    public static final ExampleWard INSTANCE = new ExampleWard();

    private ExampleWard() {
    }

    @Override
    public String key() {
        return "huasha_mirror";
    }

    @Override
    public String zh() {
        return "化煞铜镜";
    }

    @Override
    public Block block() {
        return FengshuiContent.BRONZE_MIRROR;
    }

    @Override
    public int radius() {
        return 8;
    }

    @Override
    public boolean neutralizes() {
        return true;
    }
}
