package com.example.yishufengshui;

import com.chenchen.yishu.api.DivinationSchool;
import com.chenchen.yishu.api.DivinationVerdict;
import com.chenchen.yishu.api.YishuEvents;
import com.chenchen.yishu.api.YishuRegistries;
import com.chenchen.yishu.calendar.YishuCalendar;
import com.chenchen.yishu.core.YishuRandom;
import com.chenchen.yishu.liuyao.Divination;
import com.example.yishufengshui.content.ExampleAlmanac;
import com.example.yishufengshui.content.ExampleDream;
import com.example.yishufengshui.content.ExampleFace;
import com.example.yishufengshui.content.ExampleFormation;
import com.example.yishufengshui.content.ExampleRuin;
import com.example.yishufengshui.content.ExampleWard;
import com.example.yishufengshui.content.FengshuiContent;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * 易枢 · 风水与内容扩展示例 —— 主入口。
 *
 * <p>这个示例和「yishu-addon-example」互补：那边演示门派与神煞，这边演示
 * 易枢剩下的六张注册表和另外三个事件钩子：
 * <ol>
 *   <li>{@link YishuRegistries#WARD} 镇物「化煞铜镜」；</li>
 *   <li>{@link YishuRegistries#FORMATION} 阵法「文昌阵」；</li>
 *   <li>{@link YishuRegistries#ALMANAC} 宜忌「读书习字」与「忌 读书习字」；</li>
 *   <li>{@link YishuRegistries#DREAM} 梦境「鲤跃龙门」；</li>
 *   <li>{@link YishuRegistries#FACE} 面相「书卷相」；</li>
 *   <li>{@link YishuRegistries#RUIN} 遗迹「曲水亭」；</li>
 *   <li>{@link YishuEvents#SCHOOL_READ}、{@link YishuEvents#MERIT_DELTA}、
 *       {@link YishuEvents#BACKLASH_APPLY} 三个事件钩子。</li>
 * </ol>
 *
 * <p>26.2 关键约定：没有 {@code Identifier.of(...)}，用
 * {@link Identifier#fromNamespaceAndPath(String, String)}；
 * 注册用原版 {@link Registry#register(Registry, Identifier, Object)}。
 */
public final class YishuAddonFengshui implements ModInitializer {

    public static final String MOD_ID = "yishufengshui";
    public static final Logger LOGGER = LoggerFactory.getLogger("YishuAddonFengshui");

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        LOGGER.info("[YishuAddonFengshui] 风水与内容扩展示例加载中……");

        // 方块与物品先注册，镇物要引用铜镜方块
        FengshuiContent.init();

        // ---- 六张注册表 ----
        Registry.register(YishuRegistries.WARD, id("huasha_mirror"), ExampleWard.INSTANCE);
        Registry.register(YishuRegistries.FORMATION, id("wenchang"), ExampleFormation.INSTANCE);
        Registry.register(YishuRegistries.ALMANAC, id("study"), ExampleAlmanac.STUDY);
        Registry.register(YishuRegistries.ALMANAC, id("study_forbid"), ExampleAlmanac.STUDY_FORBID);
        Registry.register(YishuRegistries.DREAM, id("qianlong"), ExampleDream.INSTANCE);
        Registry.register(YishuRegistries.FACE, id("shujuan"), ExampleFace.INSTANCE);
        Registry.register(YishuRegistries.RUIN, id("qushui_pavilion"), ExampleRuin.INSTANCE);

        // ---- 三个事件钩子 ----
        YishuEvents.SCHOOL_READ.register(YishuAddonFengshui::onSchoolRead);
        YishuEvents.MERIT_DELTA.register(YishuAddonFengshui::onMeritDelta);
        YishuEvents.BACKLASH_APPLY.register(YishuAddonFengshui::onBacklash);

        LOGGER.info("[YishuAddonFengshui] 完成：镇物 1、阵法 1、宜忌 2、梦境 1、面相 1、遗迹 1、事件钩子 3。");
    }

    /**
     * 术数解读钩子：给内置「七政四余」锦上添花。
     *
     * <p>返回非 null 即接管这次解读。这里不推翻原解读 —— 先让门派自己算一遍，
     * 再在原文案后补一句、把 blessing 微抬 0.05，演示「接管」也能是叠加式的。
     */
    private static DivinationVerdict onSchoolRead(DivinationSchool school, long worldSeed,
                                                  YishuRandom random, String subject,
                                                  YishuCalendar.Moment moment) {
        if (!"qizheng".equals(school.key())) {
            return null;
        }
        DivinationVerdict base = school.read(worldSeed, random, subject, moment);
        if (base == null) {
            return null;
        }
        List<String> lines = new ArrayList<>(base.lines());
        lines.add("§d〔问书斋〕§f示例附属模组在此添一句：今日文气，也照在你这一卦上。");
        return DivinationVerdict.of(school, base.title(), lines,
                Math.min(1.0D, base.blessing() + 0.05D));
    }

    /**
     * 功德增量钩子：喂牲畜时额外记 1 点功德。
     *
     * <p>返回 {@code null} 表示不贡献；多个附属模组的返回会累加。
     */
    private static Integer onMeritDelta(ServerPlayer player, Entity entity, String action) {
        if ("feed_animal".equals(action)) {
            return 1;
        }
        return null;
    }

    /**
     * 反噬通知钩子：内置反噬落地后触发（{@code NONE} 档不触发）。
     *
     * <p>纯通知，不接管内置逻辑。这里只补一撮烟与一句话。
     */
    private static void onBacklash(ServerLevel level, ServerPlayer player,
                                   Divination.Backlash backlash) {
        level.sendParticles(ParticleTypes.CLOUD,
                player.getX(), player.getY() + 1.2D, player.getZ(),
                12, 0.4D, 0.6D, 0.4D, 0.01D);
        player.sendSystemMessage(Component.literal(
                "§7〔问书斋〕§f这一笔反噬（" + backlash.name() + "），示例附属模组替你记下了。"));
    }
}
