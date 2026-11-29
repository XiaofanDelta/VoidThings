# ExampleDatapack

本目录是 [Void Things 整合包作者指南](../README.md) 的最小示例数据包, 演示世界交互配方与 tag 定制.

## 安装

1. 需要 Minecraft 1.20.1、Forge 与 Void Things.
2. 将整个 `ExampleDatapack` 文件夹复制到世界存档的 `datapacks/` 目录.
3. 进入世界执行 `/reload`, 再用 `/datapack list` 确认已启用.
4. 如果打包成 zip, 确保 `pack.mcmeta` 位于 zip 根目录.

## 演示内容

| 文件                                                                                    | 作用                                                 |
|:----------------------------------------------------------------------------------------|:-----------------------------------------------------|
| `data/examplepack/recipes/world_interaction/right_click/iron_block_to_black_block.json` | 手持铁镐或钻石镐右键铁块, 变为黑色方块并掉落空之碎片 |
| `data/examplepack/tags/items/example_tools.json`                                        | 自定义工具 tag, 包含铁镐与钻石镐                     |
| `data/void_things/tags/items/can_break_void_bedrock.json`                               | 向模组 tag 追加钻石镐, 使其可以触发虚空基岩配方      |
| `data/void_things/tags/items/world_interaction_jei_catalyst.json`                       | 向 JEI 催化剂 tag 追加铁镐, 用于展示分类             |

## 测试

1. 给自己一把钻石镐, 左键 `void_things:void_bedrock`: 方块应变为基岩, 并掉落空之碎片.
2. 给自己一把铁镐或钻石镐, 右键 `minecraft:iron_block`: 方块应变为 `void_things:black_block`, 并掉落空之碎片.
3. 打开 JEI 的"世界交互"分类, 铁镐应作为催化剂出现.

## 注意

- 这是一个数据包示例, 不是完整整合包.
- `data/void_things/...` 会修改模组 tag; 只想新增配方时, 保留 `data/examplepack/...` 即可.
- 示例数值仅用于演示, 正式整合包请按平衡调整.
- 测试完成后可以直接删除整个 `ExampleDatapack` 目录.
