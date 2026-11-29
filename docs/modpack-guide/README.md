# Void Things 整合包作者指南

本指南面向使用 `Void Things` 制作整合包或数据包的作者, 说明如何通过数据包定制世界交互配方与 tag.

模组开发规范见 [CONTRIBUTING.md](../../CONTRIBUTING.md), 世界观与开发进度见 [docs/Main.md](../Main.md),
已知问题见 [docs/TODO.md](../TODO.md).

## 1. 适用版本与前置

- Minecraft 1.20.1 / Forge.
- 数据包 `pack_format` 为 15.
- 配方与 tag 属于服务端数据, 修改后执行 `/reload` 即可生效.
- JEI 只影响客户端展示; 配方实际由服务端执行.
- 完整可加载的示例见 [ExampleDatapack](./ExampleDatapack/README.md).

### 1.1 最小数据包结构

```text
mypack/
├─ pack.mcmeta
└─ data/
   ├─ void_things/          # 修改模组已有 tag 或覆盖配方时使用
   │  └─ tags/items/can_break_void_bedrock.json
   └─ mypack/               # 新增内容使用自己的命名空间
      ├─ recipes/world_interaction/right_click/example.json
      └─ tags/items/example_tools.json
```

### 1.2 pack.mcmeta

```json
{
	"pack": {
		"pack_format": 15,
		"description": "My Void Things tweaks"
	}
}
```

将数据包文件夹放入世界存档的 `datapacks/` 目录, 或整合包使用的全局数据包加载器目录 (例如 OpenLoader 的数据包目录).

## 2. 世界交互配方

### 2.1 机制

世界交互配方描述"手持某工具, 对某方块左键或右键时发生什么".

- 左键只在按下瞬间 (`START`) 触发, 按住不会每 tick 重复.
- 右键只处理主手, 副手忽略.
- 匹配成功后取消原版交互: 不破坏方块、不放置方块、不打开 GUI.
- 只在服务端执行, 结果同步到客户端.
- 匹配时只检查目标方块与工具, 不检查玩家、维度或时间.

### 2.2 字段说明

|      字段      | 必填 |    类型    | 默认 | 说明                                                                      |
|:--------------:|:----:|:----------:|:----:|:--------------------------------------------------------------------------|
|     `type`     |  是  |   string   |  --  | 固定为 `void_things:world_interaction`                                    |
|   `trigger`    |  是  |   string   |  --  | `left_click` 或 `right_click`, 其他值会导致配方解析失败                   |
|    `target`    |  是  |  方块 id   |  --  | 只匹配精确方块; 同一方块的不同状态都会匹配; 不支持 tag 或 blockstate 谓词 |
|     `tool`     |  否  | ingredient |  空  | 省略或为空时, 空手也会匹配; 支持 `{"item": ...}`、`{"tag": ...}` 及其数组 |
| `output_block` |  否  |  方块 id   |  无  | 替换目标方块; 使用默认方块状态, 原方块不会掉落                            |
| `output_item`  |  否  | itemstack  |  无  | 标准 ItemStack JSON; `count` 必须大于 0; 支持可选 `nbt`                   |
| `tool_damage`  |  否  |    int     |  0   | 必须大于等于 0; 创造模式不扣耐久                                          |
|    `sound`     |  否  |  音效 id   |  无  | 在目标方块位置播放; 未注册的音效 id 不会播放声音                          |
|  `particles`   |  否  |   object   |  无  | 见下方说明; 只支持 `SimpleParticleType`                                   |

`particles` 支持的字段:

|   字段   | 必填 | 默认 | 说明                                               |
|:--------:|:----:|:----:|:---------------------------------------------------|
|  `type`  |  是  |  --  | 粒子 id, 例如 `minecraft:crit`、`minecraft:portal` |
| `count`  |  否  |  10  | 必须大于 0                                         |
| `spread` |  否  | 0.25 | 必须大于等于 0                                     |

`minecraft:dust` 这类带额外参数的粒子不是 `SimpleParticleType`, 不会生效, 日志中会出现警告.

### 2.3 完整示例

内置的虚空基岩配方位于 `data/void_things/recipes/world_interaction/left_click/void_bedrock.json`:

```json
{
	"type": "void_things:world_interaction",
	"trigger": "left_click",
	"tool": {
		"tag": "void_things:can_break_void_bedrock"
	},
	"target": "void_things:void_bedrock",
	"output_block": "minecraft:bedrock",
	"output_item": {
		"item": "void_things:empty_shard",
		"count": 1
	},
	"tool_damage": 1,
	"sound": "minecraft:block.portal.trigger",
	"particles": {
		"type": "minecraft:portal",
		"count": 30,
		"spread": 0.5
	}
}
```

逐项说明:

- `tool` 读取物品 tag `void_things:can_break_void_bedrock`, 默认只包含下界合金镐.
- `target` 只匹配 `void_things:void_bedrock`.
- `output_block` 把目标方块替换为 `minecraft:bedrock`.
- `output_item` 在方块上方掉落 1 个 `void_things:empty_shard`.
- `tool_damage` 每次触发消耗 1 点工具耐久.
- `sound` 与 `particles` 分别播放传送门音效和粒子.

### 2.4 触发与匹配

- 处理器先按 `trigger` 过滤, 再比较 `target` 与 `tool`.
- 多条配方同时匹配时, 按 **配方 id 字符串字典序**排序, 执行第一条.
- 配方 id 由文件路径决定:

```text
data/<namespace>/recipes/world_interaction/right_click/example.json
-> <namespace>:world_interaction/right_click/example
```

- 想覆盖模组自带配方, 最稳妥的方式是使用 **相同命名空间、相同路径、相同 id**. 例如用你自己的数据包提供
  `data/void_things/recipes/world_interaction/left_click/void_bedrock.json`, 会直接替换内置配方.
- 新增配方请使用自己的命名空间, 避免与模组更新冲突.
- 不要依赖 `mypack:` 与 `void_things:` 的字母顺序来抢优先级; 需要确定行为时, 让配方条件互斥或直接覆盖同 id.

### 2.5 输出与副作用

- `output_block` 使用默认方块状态. 如果目标或输出方块依赖朝向、轴向等状态, 转换后会重置.
- `output_block` 不会掉落原方块, 也不会保留方块实体数据. 需要掉落时请自行写 `output_item`.
- `output_item` 掉落在目标方块上方; `nbt` 可用于需要固定 NBT 的物品.
- `tool_damage` 通过正常耐久逻辑扣除, 工具可能因此损坏.
- 匹配成功会取消原版交互, 因此不要在同一个方块上同时依赖原版右键功能.
- 建议至少提供 `output_block` 或 `output_item` 之一; 两者都不写时, 配方只会取消交互.

### 2.6 限制

- 不读取 `conditions` 字段. 需要按模组是否安装来启用配方时, 请拆成独立数据包, 或使用支持条件的数据包工具.
- `target` 不支持 tag、blockstate 谓词或多个方块; 多个目标请写多条配方.
- 不支持实体交互、物品交互或维度限制.
- 没有概率输出、随机结果或每玩家冷却.
- `particles` 只支持简单粒子类型.
- 配方结果不会自动合并到原版配方书; 世界交互配方由本模组自己的处理器执行.

### 2.7 JEI 显示

- JEI 分类名为"世界交互".
- 工具槽来自 `tool`; 如果是 tag, JEI 会轮播 tag 内的物品.
- 目标方块显示为输入, `output_block` 与 `output_item` 显示为输出.
- JEI 分类的催化剂由物品 tag `void_things:world_interaction_jei_catalyst` 控制.
- 该 tag 默认包含 `#void_things:can_break_void_bedrock` 和 `void_things:void_bedrock`, 因此向 `can_break_void_bedrock`
  添加工具时, 它也会自动成为 JEI 催化剂.
- 如果把催化剂 tag 用 `"replace": true` 清空, 该分类将没有任何催化剂, 玩家无法通过物品的用途查询进入.

## 3. Tag 自定义

### 3.1 本模组 tag 一览

| Tag                                          |    类型     | 默认值                                                            | 用途                                               |
|:---------------------------------------------|:-----------:|:------------------------------------------------------------------|:---------------------------------------------------|
| `void_things:can_break_void_bedrock`         |    物品     | `minecraft:netherite_pickaxe`                                     | 内置虚空基岩配方的工具; 同时被 JEI 催化剂 tag 引用 |
| `void_things:world_interaction_jei_catalyst` |    物品     | `#void_things:can_break_void_bedrock`、`void_things:void_bedrock` | JEI 世界交互分类的催化剂                           |
| `void_things:tree_logs`                      | 方块 + 物品 | 树干、树顶、树根                                                  | 物品 tag 被 `tree_planks4` 配方读取                |
| `void_things:smithing_templates`             |    物品     | `#minecraft:trim_templates`、下界升级模板、空之模板               | 被 `empty_smithing_template` 配方读取              |
| `void_things:empty_things`                   |    物品     | 空系列全部物品                                                    | 材料归类; 当前内置配方未直接引用                   |

说明:

- `can_break_void_bedrock`: 向其中添加镐、锤等工具, 就能用同一套内置配方处理虚空基岩, 不必新增配方.
- `world_interaction_jei_catalyst`: 只影响 JEI 显示, 不影响实际触发. 可以添加"能展示分类但未必能触发配方"的物品.
- `tree_logs`: 方块 tag 与物品 tag 同名. `tree_planks4` 读取的是 **物品 tag**, 只改方块 tag 不会影响合成.
- `smithing_templates`: 向其中添加模板后, 该模板可以被"8 个空之粒 + 1 个模板"转换为 2 个空之模板, 注意平衡.
- `empty_things`: 适合让其他模组或整合包识别空系列材料, 当前不参与内置配方.

### 3.2 添加与替换 Tag

修改模组已有 tag 时, 文件名和目录必须与 tag 的命名空间一致:

```text
data/void_things/tags/items/can_break_void_bedrock.json
-> void_things:can_break_void_bedrock
```

注意: 这里的 `void_things` 是 **tag 的命名空间**, 不是你的整合包名. 如果把文件放在
`data/mypack/tags/items/can_break_void_bedrock.json`, 定义的是 `mypack:can_break_void_bedrock`, 模组不会读取.

追加条目 (默认行为):

```json
{
	"values": [
		"minecraft:diamond_pickaxe"
	]
}
```

整体替换:

```json
{
	"replace": true,
	"values": [
		"void_things:void_bedrock",
		"#void_things:can_break_void_bedrock",
		"minecraft:diamond_pickaxe"
	]
}
```

引用其他 tag 时使用 `#namespace:path`. 可选模组条目可以写成:

```json
{
	"values": [
		{
			"id": "create:wrench",
			"required": false
		}
	]
}
```

规则:

- 物品 tag 放 `data/<namespace>/tags/items/`, 方块 tag 放 `data/<namespace>/tags/blocks/`.
- 方块注册项和物品注册项是两套 registry; 需要同时在两边生效时, 两个 tag 都要写.
- 多个数据包会合并同一个 tag; `"replace": true` 会覆盖已有值, 最终结果受数据包优先级影响.
- 修改后执行 `/reload`; tag 变化会影响所有读取该 tag 的模组.

### 3.3 通用 Tag

本模组的内置配方会读取以下通用 tag:

|         Tag         |   被哪个内置配方读取   | 说明                                         |
|:-------------------:|:----------------------:|:---------------------------------------------|
|    `forge:glass`    |     `safety_glass`     | 8 个玻璃类物品 + 1 个空之粒合成 8 个安全玻璃 |
| `forge:dyes/black`  |     `black_block`      | 黑色染料类物品参与黑色方块配方               |
| `forge:dyes/purple` |     `purple_block`     | 紫色染料类物品参与紫色方块配方               |
|   `forge:ingots`    | `smithing/empty_ingot` | 锭类物品参与空之锭锻造                       |

本模组还会向以下通用 tag 写入自己的物品或方块:

- `forge:eggs`、`forge:ingots`、`forge:nuggets`、`forge:plates`、`forge:rods`
- `forge:glass`、`forge:stone`、`forge:storage_blocks`
- `minecraft:planks`、`minecraft:logs`、`minecraft:leaves`、`minecraft:stone_bricks`
- `minecraft:music_discs`

`minecraft:trim_templates` 由 `void_things:smithing_templates` 引用, 但本模组不会向其写入物品.

整合包可以向这些通用 tag 添加其他模组的材料来做统一, 但要注意通用 tag 是全局的, 会影响所有读取它的模组.

### 3.4 常见坑

- **目录命名空间写错**: 修改模组 tag 时把文件放进自己的命名空间, 结果新建了一个无人读取的 tag.
- **物品 tag 与方块 tag 混用**: 合成配方读取的是物品 tag; 只改 `tags/blocks` 不会影响物品合成.
- **`replace: true` 用得太随意**: 会清空模组默认值, 例如把 JEI 催化剂清空.
- **可选模组没写 `required: false`**: 未安装该模组时整条 tag 可能加载失败.
- **忘记 `/reload`**: 数据包文件已改, 但服务器仍在使用旧 tag 或配方.
- **把 `target` 写成 tag**: `target` 只接受单个方块 id.

## 4. 调试与排查

|      现象      | 可能原因                                      | 处理                                                          |
|:--------------:|:----------------------------------------------|:--------------------------------------------------------------|
| 配方完全不触发 | 数据包未启用、未 `/reload`、`trigger` 写错    | `/datapack list`; 检查日志; 核对 `left_click` / `right_click` |
|   左键没反应   | 目标方块不精确、工具不匹配、不是 `START` 阶段 | 核对 `target` 与 `tool`; 单击而不是按住                       |
|   右键没反应   | 使用了副手、目标或工具不匹配                  | 换主手; 核对 `target` 与 `tool`                               |
|   方块没变化   | 没有写 `output_block`、方块 id 拼错           | 检查字段与注册 id                                             |
|   没有掉落物   | 没有写 `output_item`、`count` 为 0            | 检查 `output_item`; 看日志中的配方解析错误                    |
|    没有声音    | `sound` 无效                                  | 换成已注册的音效 id                                           |
|    没有粒子    | 粒子 id 无效或不是 `SimpleParticleType`       | 先用 `minecraft:crit` 测试                                    |
| JEI 不显示分类 | 配方解析失败、催化剂 tag 被清空               | 看日志; 检查 `world_interaction_jei_catalyst`                 |

排查顺序建议:

1. 看 `logs/latest.log` 是否有配方或 tag 解析错误.
2. 执行 `/reload`, 再用 `/datapack list` 确认数据包已启用.
3. 用最简单的物品和方块复现, 再逐步加回 tag、音效和粒子.
4. 在专用服务器测试一次, 确认客户端与服务端行为一致.

## 5. 兼容与平衡建议

- 新增配方与 tag 使用自己的命名空间, 不要修改模组 jar.
- 只在确实要覆盖内置行为时使用 `void_things:` 命名空间和相同 id.
- 本模组的世界交互序列化器不处理 `conditions`; 需要按模组组合启用时, 拆成独立数据包.
- 可选模组的条目使用 `"required": false`, 避免缺模组时整条 tag 失效.
- 修改 `forge:ingots`、`forge:glass` 这类通用 tag 前, 先确认没有其他模组依赖同一 tag.
- 示例数据包中的数值 (伤害、掉落、粒子) 仅用于演示, 正式整合包请按平衡调整.

## 6. 示例数据包

[ExampleDatapack](./ExampleDatapack/README.md) 是一个可直接加载的最小数据包, 演示:

- 新增一条 `right_click` 世界交互配方.
- 新建自定义工具 tag `examplepack:example_tools`.
- 向 `void_things:can_break_void_bedrock` 追加钻石镐.
- 向 `void_things:world_interaction_jei_catalyst` 追加铁镐, 用于 JEI 展示.

安装与测试步骤见 [ExampleDatapack/README.md](./ExampleDatapack/README.md).
