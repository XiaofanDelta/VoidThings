# Void Things 模组更新日志
## 1.0.0
 - 新增 `void_things:water` 流体、液块与水桶
 - 新增 `暗影残响` 效果
 - 新增 `void_things:egg` 落入原版水源的污染交互
 - 迁移数据生成, 统一生成方块状态/模型/战利品表/语言文件
 - 更新协作文档 `CONTRIBUTING.md`, 新增版本管理、Dev 模式、Git 提交与叙事规范
 - 新增 `docs/TODO.md`, 记录开发待办与已知问题
 - 规范 `docs/Main.md` 排版, 移除标题 emoji, 统一半角标点并修正链接与颜色代码
 - 将 `docs/Main.md` 的开发待办迁移至 `docs/TODO.md`
 - 新增 `docs/Agent.md`, 说明新对话的阅读顺序与 `.dsh-tools` 用途
 - 新增 `docs/MCR-Legacy/`, 归档旧 MCreator 工程 `more_item` 的设定、可复用脚本与移植说明
 - 更新 `docs/MCR-Legacy/`, 标注原工程已删除, 新增 `Textures.md` 记录贴图来源、现存情况与重绘计划
 - 修正语言文本与“静态贴图”的文档口径 (`CONTRIBUTING.md`、`docs/TODO.md`、`docs/Agent.md`、`docs/Main.md`)
 - 修复部分方块因遮挡剔除异常导致相邻面缺失的问题
 - 修复 `void_things:water` 名称显示与属性
 - 新增基岩碎片 Tooltip 描述
 - 修复`锻造模版(空之转换)`的槽位纹理丢失和翻译键问题
- 将虚空基岩交互改为 `void_things:world_interaction` 配方, 工具由 `#void_things:can_break_void_bedrock` 标签控制
- 新增 `#void_things:world_interaction_jei_catalyst` 催化剂标签, JEI 催化剂改为读取该标签
- 移除 `usableItems` 配置项, 工具白名单只由标签控制
- JEI 世界交互类别改为读取真实配方, 支持左键 / 右键触发与标签工具轮播
- 新增整合包作者指南 `docs/modpack-guide/README.md` 与示例数据包 `docs/modpack-guide/ExampleDatapack`

## 0.0.2
 - 重命名模组名为 *【无物】*
 - 添加了一些建筑方块和材料
 - 【虚空遗迹】结构
 - 【左键点击】JEI 配方
 - 部分物品配方
 - 【？？】唱片
 - \* 他在树后面
 - 添加了`锻造模版(空之转换)`

## 0.0.1
 - 初始项目构建
 - 加入了`空之锭`，`空之粒`，`空之锭块`等物品

# Void Things Mod Update Logs
## 1.0.0
 - Added `void_things:water` fluid, liquid block and bucket
 - Added `Darkness Echo` effect
 - Added `void_things:egg` contamination when dropped into vanilla water
 - Migrated data generation for blockstates/models/loot/lang
 - Updated the `CONTRIBUTING.md` collaboration guide with versioning, dev mode, commit and narrative rules
 - Added `docs/TODO.md` to track development TODOs and known issues
 - Normalized `docs/Main.md` formatting, removed heading emojis, unified punctuation and fixed links/color codes
 - Moved development TODOs from `docs/Main.md` to `docs/TODO.md`
 - Added `docs/Agent.md` for the reading order and `.dsh-tools` usage
 - Added `docs/MCR-Legacy/` archiving the legacy MCreator project `more_item` with its settings, reusable scripts and porting notes
 - Updated `docs/MCR-Legacy/` to mark the original project as deleted and added `Textures.md` for texture provenance, current coverage and redraw plans
 - Clarified the wording for language text and "static texture" in `CONTRIBUTING.md`, `docs/TODO.md`, `docs/Agent.md` and `docs/Main.md`
 - Fixed missing adjacent faces on some blocks caused by incorrect occlusion culling
 - Fixed `void_things:water` name display and properties
 - Added a tooltip description for the Bedrock Shard
 - Fixed translation keys and slot icons for the `Smithing Template(Empty Conversion)`
- Changed the Void Bedrock interaction to `void_things:world_interaction` recipes, with tools controlled by
  `#void_things:can_break_void_bedrock`
- Added the `#void_things:world_interaction_jei_catalyst` catalyst tag; JEI catalysts now read from it
- Removed the `usableItems` config option; the tool whitelist is controlled only by tags
- The JEI world interaction category now reads real recipes, supporting left/right click and cycling tag tools
- Added a modpack author guide at `docs/modpack-guide/README.md` and an example datapack at
  `docs/modpack-guide/ExampleDatapack`

## 0.0.2
 - Renamed Mod Name to *Void Things*
 - Added some building blocks and materials
 - *Void Ruins* Structure
 - *Left Click* JEI recipe
 - Recipes of some items
 - *???* Music Disc
 - \* He is behind the tree
 - Added `Smithing Template(Empty Conversion)`

## 0.0.1
 - Initial project build
 - Added `Empty Ingot`, `Empty Nugget`, `Empty Inogt Block` and so on items