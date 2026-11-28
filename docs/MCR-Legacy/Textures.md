# MCR 内容贴图现状

旧 MCreator 工程已删除, 原始贴图文件一并丢失. 本文件记录**当前 `void_things` 仓库中承担旧工程内容用途的贴图**, 以及重绘计划.

## 一、来源图例

|   标记   | 含义                                          |
| :------: | :-------------------------------------------- |
|   原稿   | 从旧 `more_item` 工作区取得, 未改动           |
|   重绘   | 自己重新绘制的版本                            |
| 另一 MCR | 从另一个 MCreator 工作区取得                  |
|   自有   | `void_things` 自己新增的内容, 旧工程没有      |

## 二、已就位

### 2.1 空系列材料

目录: `src/main/resources/assets/void_things/textures/item/material/empty/`

| 当前文件                | 对应旧工程贴图             |  来源  |
| :---------------------- | :------------------------- | :----: |
| `ingot.png`             | `empty_ingot.png`          |  原稿  |
| `nugget.png`            | `empty_nugget.png`         |  原稿  |
| `stick.png`             | `empty_stick.png`          |  原稿  |
| `plate.png`             | `empty_plate.png`          |  原稿  |
| `component.png`         | `empty_parts.png`          |  原稿  |
| `dust.png`              | `empty_dust.png`           |  原稿  |
| `ball.png`              | `empty_ball.png`           |  原稿  |
| `amethyst_shard.png`    | `empty_amethyst_shard.png` |  原稿  |
| `diamond.png`           | `empty_diamond.png`        |  原稿  |
| `emerald.png`           | `empty_emerald.png`        |  原稿  |
| `lapis_lazuli.png`      | `empty_lapis_lazuli.png`   |  原稿  |
| `pottery_sherd.png`     | `empty_pottery_sherd.png`  |  原稿  |
| `quartz.png`            | `empty_quartz.png`         |  原稿  |
| `shard.png`             | 无                         |  自有  |
| `smithing_template.png` | 无                         |  自有  |

### 2.2 空系列工具与护甲

目录: `.../textures/item/tools/empty/`

| 当前文件         | 对应旧工程贴图         |  来源  |
| :--------------- | :--------------------- | :----: |
| `pickaxe.png`    | `empty_pickaxe.png`    |  原稿  |
| `axe.png`        | `empty_axe.png`        |  原稿  |
| `shovel.png`     | `empty_shovel.png`     |  原稿  |
| `hoe.png`        | `empty_hoe.png`        |  原稿  |
| `sword.png`      | `empty_sword.png`      |  原稿  |
| `shield.png`     | `empty_shield.png`     |  原稿  |
| `helmet.png`     | `empty_helmet.png`     |  原稿  |
| `chestplate.png` | `empty_chestplate.png` |  原稿  |
| `leggings.png`   | `empty_leggings.png`   |  原稿  |
| `boots.png`      | `empty_boots.png`      |  原稿  |
| `hammer.png`     | `empty_hammer.png`     |  原稿  |
| `wrench.png`     | `empty_wrench.png`     |  原稿  |

护甲穿戴材质: `.../textures/models/armor/empty_armor_layer_1.png`、`empty_armor_layer_2.png`, 对应旧工程同名文件, 原稿.

### 2.3 黑白系列与功能物品

目录: `.../textures/item/material/`

| 当前文件                 | 对应旧工程贴图       |  来源  |
|:-------------------------|:---------------------|:------:|
| `black/ingot.png`        | `black_ingot.png`    |  重绘  |
| `black/ingot_unused.png` | `black_ingot.png`    |  原稿  |
| `black/nugget.png`       | 无                   |  自有  |
| `white/ingot.png`        | `white_ingot.png`    |  重绘  |
| `white/ingot_unused.png` | `white_ingot.png`    |  原稿  |
| `white/nugget.png`       | 无                   |  自有  |
| `precision_core.png`     | `precision_core.png` |  原稿  |

`.../textures/item/tools/hammer_of_justice.png` 来自**另一 MCreator 工作区**, 不属于 `more_item`.

### 2.4 方块

| 当前文件                                                    | 对应旧工程贴图                               |   来源   | 备注                                                            |
| :---------------------------------------------------------- | :------------------------------------------- | :------: | :-------------------------------------------------------------- |
| `block/material/black_ingot_block.png`                      | `black_ingot_block.png`                      |   重绘   |                                                                 |
| `block/material/white_ingot_block.png`                      | `white_block.png`                            |   重绘   | 旧 `more_item_ground.png` 与旧 `white_ingot_block` 同图, 已删除 |
| `block/material/empty_ingot_blcok/top.png` 等 3 张          | `empty_ingot_block_{top,side,bottom}.png`    |   原稿   | 目录名拼写错误 (`blcok`)                                        |
| `block/material/advanced_fuser/{top,bottom,side,front}.png` | `advanced_fuser_{top,bottom,side,front}.png` |   原稿   |                                                                 |
| `block/material/unconverted/{black,white}/0.png` ~ `2.png`  | 无                                           |   自有   | 黑白化 `stage 0~2`, 旧工程未实现                                |
| `block/material/iron.png`                                   | 无                                           | 另一 MCR | 来源工作区未归档                                                |
| `block/ore/void_bedrock/empty_ore.png`                      | 不是旧 `empty_ore.png`                       |   自有   | 空矿已放弃, 但这个不是空矿                                      |

### 2.5 GUI

| 当前文件                   | 对应旧工程贴图 |  来源  | 说明         |
| :------------------------- | :------------- | :----: | :----------- |
| `gui/test.png`             | 无             |  自有  | JEI 测试用   |
| `gui/block_left_click.png` | 无             |  自有  | JEI 左键配方 |

## 三、不再需要的贴图

以下旧工程贴图已被明确排除, **不需要恢复或重绘**:

| 旧工程贴图                                              | 原因                                                         |
| :------------------------------------------------------ | :----------------------------------------------------------- |
| `screens/more_item_ground.png`                          | 与旧 `white_ingot_block` 贴图完全相同, 已删除                |
| `item/empty_ore.png`                                    | 空矿设定已放弃, 不再移植                                     |
| `empty_ore_block_top.png` / `_side.png` / `_bottom.png` | 同上                                                         |
| `item/empty_boot.png`                                   | 单只空靴不再复用; 现有 `boots.png` 为成对版本                |
| `item/empty_hammer_head.png`                            | 纯合成用料, 合成将改用非原版工作台的新方式, 不再需要独立物品 |

## 四、待重绘

| 项目                            |     状态     | 说明                                                         |
| :------------------------------ | :----------: | :----------------------------------------------------------- |
| 高级融合器 GUI 全套             | **全面重绘** | 背景 180 x 166, 以及 `step1~4`、黑白锭槽图标; 原布局仅作参考 |
| 铁板 `iron_plate`               | 正式版前重绘 | 贴图简单, 可后置; 可能仍会使用                               |
| 金板 `gold_plate`               | 正式版前重绘 | 同上                                                         |
| 黑曜石破坏者 `obsidian_breaker` | 正式版前重绘 | 贴图简单, 可后置; 可能仍会使用                               |

另外, 旧工程的模型、方块状态、战利品表与配方 JSON 均未归档, 已随工程删除; 可参考 [Setting.md](./Setting.md) 中的表格重建.

## 五、维护提示

1. 新增或重绘贴图后, 在本文件对应表中补一行, 并填写来源, 保持清单与仓库一致.
2. 引用贴图时遵循 [CONTRIBUTING.md](../../CONTRIBUTING.md): 资源路径通过 `VoidThings.loadResource` / `VoidThings.loadGui` 生成, 不手写命名空间字符串.
3. 目录名 `empty_ingot_blcok` 在正式注册前改为 `empty_ingot_block`, 并同步本文件与代码引用.
4. `block/ore/void_bedrock/empty_ore.png` 不属于空矿, 保留
