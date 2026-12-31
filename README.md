# 易枢风水与内容扩展示例（Yishu Addon Fengshui）

这是**易枢（Yishu）**的第二个示例附属模组，和第一个示例（`yishu-addon-example`）
互补：第一个演示门派、神煞与自定义方块，这个演示剩下的六张注册表和另外三个事件钩子。

> 易枢本体仓库：<https://github.com/CinMnya/mcyishu>

它做了这些事：

1. 注册镇物 **「化煞铜镜」**（`huasha_mirror`，方块 `bronze_mirror`）→ 放置后进入镇物清单，风水评级查询附近化煞之物时计入，半径 8 格；
2. 注册阵法 **「文昌阵」**（`wenchang`）→ 用「文昌阵盘」右键地面布阵，阵内每 60 刻获得急迫与幸运；
3. 注册两条宜忌 **「宜 读书习字」**（`study`）与 **「忌 读书习字」**（`study_forbid`）→ 进入每日黄历候选池；
4. 注册一场吉梦 **「鲤跃龙门」** → 进入每日梦象池，抽中后按吉梦结算；
5. 注册一种面相 **「书卷相」**（`luck = 2`，贵人线）→ 进入村民面相池，潜行照镜可传名招募；
6. 注册一处遗迹 **「曲水亭」**（`qushui_pavilion`，主世界，水属性）→ 进入遗迹坐标与机关判定体系；
7. 挂接三个事件钩子：
   - `SCHOOL_READ` → 给内置「七政四余」的解读补一句文气，并把 `blessing` 微抬 0.05；
   - `MERIT_DELTA` → 喂牲畜时额外记 1 点功德；
   - `BACKLASH_APPLY` → 反噬落地后补一撮烟与一句提示。

---

## 一、目录结构

```
yishu-addon-fengshui/
├── build.gradle                  # 依赖易枢本体 1.2.0-beta.1 + fabric-api + fabric-loader
├── settings.gradle
├── gradle.properties             # 版本号必须与易枢本体一致
└── src/main/
    ├── java/com/example/yishufengshui/
    │   ├── YishuAddonFengshui.java         # 主入口（注册内容 + 挂事件）
    │   └── content/
    │       ├── FengshuiContent.java        # 方块/物品/创造栏
    │       ├── WenchangDisc.java           # 文昌阵盘物品（调用 FormationSystem.place）
    │       ├── ExampleWard.java            # 镇物：实现 WardEntry
    │       ├── ExampleFormation.java       # 阵法：实现 FormationEntry
    │       ├── ExampleAlmanac.java         # 宜忌：实现 AlmanacEntry（宜/忌一对）
    │       ├── ExampleDream.java           # 梦境：实现 DreamEntry
    │       ├── ExampleFace.java            # 面相：实现 FaceEntry
    │       └── ExampleRuin.java            # 遗迹：实现 RuinEntry
    ├── resources/
    │   ├── fabric.mod.json
    │   ├── assets/yishufengshui/           # 模型/贴图/语言/方块状态/物品模型映射
    │   └── data/yishufengshui/             # 配方与方块掉落表
```

---

## 二、前置条件

1. **先发布易枢本体到本地 Maven**（在易枢工程根目录执行）：

   ```bash
   gradle publishToMavenLocal
   ```

   这会把 `com.chenchen.yishu:yishu:1.2.0-beta.1+26.2` 装进 `~/.m2/repository`。

2. **版本号对齐**：本工程 `gradle.properties` 里的 `minecraft_version / loader_version /
   fabric_version / loom_version` 必须与易枢本体完全一致（MC 26.2 未混淆线 + Java 25）。

---

## 三、构建

```bash
gradle build
```

产物在 `build/libs/yishu-addon-fengshui-1.0.0+26.2.jar`。

把易枢本体的 jar 和这个 jar 一起放进 mods 目录即可。

---

## 四、验证

进游戏后：

- 创造模式物品栏里应出现「易枢·风水示例」标签，含「化煞铜镜」「文昌阵盘」；
- 输入 `/yishu oracle qizheng` → 七政四余的解读末尾多出一行「〔问书斋〕……」；
- 打开黄历（`/yishu almanac` 或每日播报）→ 可能抽到「宜 读书习字」或「忌 读书习字」；
- 放置「化煞铜镜」→ 聊天栏提示「化煞铜镜已立，方圆 8 格凶地渐化」，在它 8 格内看风水评级会被抬一档；
- 手持「文昌阵盘」右键地面 → 聊天栏提示文昌阵布下，站在阵内获得急迫与幸运；
- 睡一觉醒来看聊天栏 → 可能梦到「梦见鲤跃龙门，水声拍岸」；
- 用相面镜照村民 → 可能照出「书卷相」；
- 喂养牲畜 → `/yishu merit` 里的功德比内置规则多 1 点；
- 触发反噬（一天内多次占卜）→ 聊天栏出现「〔问书斋〕这一笔反噬……」，身上冒烟。

关于遗迹：`RUIN` 注册后进入 `Ruins.sites()` 的坐标推算与 `Ruins.nearest()` 的最近匹配，
祭坛核心交互会按最近一座判定；`/yishu ruins` 列表目前是本体硬编码的九座，不会列出
附属注册的遗迹，也不会为它生成结构。示例里的「曲水亭」是规则层的演示，不附带世界生成模板。

---

## 五、怎么改成你自己的附属模组

1. 改 `gradle.properties` 里的 `mod_id / mod_version / maven_group / archives_base_name`；
2. 改 `fabric.mod.json` 里的 `id / name / description / authors`；
3. 按 `content/` 下的类作模板实现接口，注册进对应的 `YishuRegistries`；
4. 事件在 `YishuAddonFengshui.onInitialize()` 里用 `YishuEvents.XXX.register(...)` 挂接。

更完整的扩展点说明见易枢本体的 `docs/ADDON.md`：
<https://github.com/CinMnya/mcyishu/blob/main/docs/ADDON.md>

---

## 六、关键约定（26.2 特有，照抄 1.21.x 会崩）

- **没有** `Identifier.of(...)`，用 `Identifier.fromNamespaceAndPath(ns, path)`；
- 依赖配置用普通 `implementation`，不是 `modImplementation`；
- 无 mappings / 无 `remapJar`，产物就是 `jar`；
- 注册用原版 `Registry.register(registry, id, value)`；
- 方块/物品的 `Properties` 必须 `.setId(ResourceKey)`，否则启动即崩；
- 方块资源缺一不可：`blockstates` + `models/block` + `models/item` + `items/<id>.json`（1.21.4+ 物品模型映射）+ 贴图 + `lang`；
- 布自定义阵法调用 `FormationSystem.place(level, player, pos, kind)`，`kind` 与注册时的 key 一致。
