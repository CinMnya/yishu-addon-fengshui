package com.example.yishufengshui.content;

import com.chenchen.yishu.api.FormationEntry;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/**
 * 示例阵法 —— 文昌阵。
 *
 * <p>实现 {@link FormationEntry} 并注册进 {@code YishuRegistries.FORMATION}。
 * {@link #applyTick} 每 60 刻对站在阵内的玩家触发一次：这里给急迫（笔快）
 * 与幸运（文思顺）各 120 刻 —— 时长与内置阵法同一节奏，不会越叠越长。
 */
public final class ExampleFormation implements FormationEntry {

    public static final ExampleFormation INSTANCE = new ExampleFormation();

    /** 阵法周期 60 刻；效果给 120 刻，覆盖到下一次触发。 */
    private static final int EFFECT_TICKS = 60 * 2;

    private ExampleFormation() {
    }

    @Override
    public String key() {
        return "wenchang";
    }

    @Override
    public String zh() {
        return "文昌阵";
    }

    @Override
    public void applyTick(ServerPlayer player, ServerLevel level, BlockPos center) {
        player.addEffect(new MobEffectInstance(
                MobEffects.HASTE, EFFECT_TICKS, 0, true, false, true));
        player.addEffect(new MobEffectInstance(
                MobEffects.LUCK, EFFECT_TICKS, 0, true, false, true));
    }
}
