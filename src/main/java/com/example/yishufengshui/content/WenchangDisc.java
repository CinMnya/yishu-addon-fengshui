package com.example.yishufengshui.content;

import com.chenchen.yishu.system.FormationSystem;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

/**
 * 文昌阵盘 —— 布下附属模组自定义的阵法。
 *
 * <p>参照本体阵盘的用法：右键地面得到落点，交给
 * {@link FormationSystem#place(ServerLevel, ServerPlayer, BlockPos, String)}
 * 记下阵眼，kind 填注册进 {@code YishuRegistries.FORMATION} 的 key。
 * 阵的效果由 {@link ExampleFormation#applyTick} 每 60 刻兑现。
 */
public class WenchangDisc extends Item {

    /** 与 {@link ExampleFormation#key()} 一致。 */
    public static final String FORMATION_KEY = "wenchang";

    public WenchangDisc(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();
        if (player == null || level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        if (!(level instanceof ServerLevel server)
                || !(player instanceof ServerPlayer serverPlayer)) {
            return InteractionResult.SUCCESS_SERVER;
        }
        BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
        String message = FormationSystem.place(server, serverPlayer, pos, FORMATION_KEY);
        if (message != null) {
            if (!player.getAbilities().instabuild) {
                context.getItemInHand().shrink(1);
            }
            level.playSound(null, pos, SoundEvents.BELL_BLOCK,
                    SoundSource.PLAYERS, 0.9F, 0.6F);
            serverPlayer.sendSystemMessage(Component.literal("§b【易枢·阵盘】§f" + message));
        }
        return InteractionResult.SUCCESS_SERVER;
    }
}
