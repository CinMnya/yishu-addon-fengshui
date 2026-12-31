package com.example.yishufengshui.content;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;

import com.example.yishufengshui.YishuAddonFengshui;

/**
 * 示例内容注册 —— 镇物方块与阵盘物品。
 *
 * <p>26.2 关键约定：
 * <ul>
 *   <li>{@link BlockBehaviour.Properties} / {@link Item.Properties} 都必须
 *       {@code setId(ResourceKey)}，否则启动即崩；</li>
 *   <li>方块要有 {@link BlockItem} 才拿得到手上；</li>
 *   <li>方块资源缺一不可：{@code blockstates} + {@code models/block} +
 *       {@code models/item} + {@code items/<id>.json} + 贴图 + {@code lang}；</li>
 *   <li>物品（非方块）也要 {@code models/item} + {@code items/<id>.json} + 贴图。</li>
 * </ul>
 */
public final class FengshuiContent {

    private FengshuiContent() {
    }

    // ==================================================================== 方块

    /** 化煞铜镜：立起之后为附近 8 格化解凶地，走镇物注册表。 */
    public static final Block BRONZE_MIRROR = registerBlock("bronze_mirror",
            Block::new,
            BlockBehaviour.Properties.of()
                    .setId(blockKey("bronze_mirror"))
                    .mapColor(MapColor.METAL)
                    .strength(3.0F, 6.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)
                    .lightLevel(state -> 7));

    // ==================================================================== 物品

    /** 文昌阵盘：右键地面布下「文昌阵」，走阵法注册表。 */
    public static final Item WENCHANG_DISC = registerItem("wenchang_disc",
            new WenchangDisc(new Item.Properties()
                    .setId(itemKey("wenchang_disc"))
                    .stacksTo(16)));

    // ==================================================================== 创造物品栏

    public static final ResourceKey<CreativeModeTab> TAB_KEY =
            ResourceKey.create(Registries.CREATIVE_MODE_TAB, YishuAddonFengshui.id("main"));

    public static final CreativeModeTab TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            YishuAddonFengshui.id("main"),
            FabricCreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.yishufengshui.main"))
                    .icon(() -> new ItemStack(BRONZE_MIRROR))
                    .displayItems((parameters, output) -> {
                        output.accept(BRONZE_MIRROR);
                        output.accept(WENCHANG_DISC);
                    })
                    .build());

    // ==================================================================== 工具方法

    private static ResourceKey<Block> blockKey(String path) {
        return ResourceKey.create(Registries.BLOCK, YishuAddonFengshui.id(path));
    }

    private static ResourceKey<Item> itemKey(String path) {
        return ResourceKey.create(Registries.ITEM, YishuAddonFengshui.id(path));
    }

    private static Block registerBlock(String name,
                                       java.util.function.Function<BlockBehaviour.Properties, Block> factory,
                                       BlockBehaviour.Properties properties) {
        Block block = factory.apply(properties);
        Registry.register(BuiltInRegistries.BLOCK, YishuAddonFengshui.id(name), block);
        Registry.register(BuiltInRegistries.ITEM, YishuAddonFengshui.id(name),
                new BlockItem(block, new Item.Properties()
                        .setId(itemKey(name))
                        .useBlockDescriptionPrefix()));
        return block;
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, YishuAddonFengshui.id(name), item);
    }

    /** 触发类加载（静态字段初始化即完成注册）。 */
    public static void init() {
    }
}
