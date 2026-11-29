package nothing.xiaofan_delta.void_things.datagen.tags;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import nothing.xiaofan_delta.void_things.VoidThings;
import nothing.xiaofan_delta.void_things.common.register.VTBlocks;
import nothing.xiaofan_delta.void_things.common.register.VTItems;
import nothing.xiaofan_delta.void_things.common.register.VTMusicDisc;
import nothing.xiaofan_delta.void_things.common.register.VTTags;
import nothing.xiaofan_delta.void_things.utils.NamespaceUtils;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * 物品标签生成.
 * <p>
 * 与方块同名的标签 (玻璃 / 石头 / 存储块 / 树叶 / 原木 / 木板 / 石砖 / tree_logs)
 * 直接从 {@link VTBlockTagsProvider} 复制, 其余物品标签单独声明.
 */
public class VTItemTagsProvider extends ItemTagsProvider {
	public static final TagKey<Item> FORGE_GLASS = itemTag(NamespaceUtils.FORGE, "glass");
	public static final TagKey<Item> FORGE_STONE = itemTag(NamespaceUtils.FORGE, "stone");
	public static final TagKey<Item> FORGE_STORAGE_BLOCKS = itemTag(NamespaceUtils.FORGE, "storage_blocks");
	public static final TagKey<Item> FORGE_EGGS = itemTag(NamespaceUtils.FORGE, "eggs");
	public static final TagKey<Item> FORGE_INGOTS = itemTag(NamespaceUtils.FORGE, "ingots");
	public static final TagKey<Item> FORGE_NUGGETS = itemTag(NamespaceUtils.FORGE, "nuggets");
	public static final TagKey<Item> FORGE_PLATES = itemTag(NamespaceUtils.FORGE, "plates");
	public static final TagKey<Item> FORGE_RODS = itemTag(NamespaceUtils.FORGE, "rods");

	public static final TagKey<Item> MINECRAFT_LEAVES = itemTag(NamespaceUtils.MINECRAFT, "leaves");
	public static final TagKey<Item> MINECRAFT_LOGS = itemTag(NamespaceUtils.MINECRAFT, "logs");
	public static final TagKey<Item> MINECRAFT_PLANKS = itemTag(NamespaceUtils.MINECRAFT, "planks");
	public static final TagKey<Item> MINECRAFT_STONE_BRICKS = itemTag(NamespaceUtils.MINECRAFT, "stone_bricks");
	public static final TagKey<Item> MINECRAFT_MUSIC_DISCS = itemTag(NamespaceUtils.MINECRAFT, "music_discs");
	public static final TagKey<Item> MINECRAFT_TRIM_TEMPLATES = itemTag(NamespaceUtils.MINECRAFT, "trim_templates");

	public static final TagKey<Item> TREE_LOGS = itemTag(VoidThings.MODID, "tree_logs"); // 合成材料标签, 可以合成 4 个木板
	public static final TagKey<Item> EMPTY_THINGS = itemTag(VoidThings.MODID, "empty_things");
	public static final TagKey<Item> SMITHING_TEMPLATES = itemTag(VoidThings.MODID, "smithing_templates");

	public VTItemTagsProvider(
			PackOutput output,
			CompletableFuture<HolderLookup.Provider> lookupProvider,
			CompletableFuture<TagsProvider.TagLookup<Block>> blockTags,
			ExistingFileHelper existingFileHelper
	) {
		super(output, lookupProvider, blockTags, VoidThings.MODID, existingFileHelper);
	}

	private static TagKey<Item> itemTag(String namespace, String path) {
		return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(namespace, path));
	}

	@Override
	protected void addTags(HolderLookup.@NotNull Provider provider) {
		tag(FORGE_EGGS)
				.add(VTItems.EGG.get());
		tag(FORGE_INGOTS)
				.add(VTItems.EMPTY_INGOT.get());
		tag(FORGE_NUGGETS)
				.add(VTItems.EMPTY_NUGGET.get());
		tag(FORGE_PLATES)
				.add(VTItems.EMPTY_PLATE.get());
		tag(FORGE_RODS)
				.add(VTItems.EMPTY_STICK.get());

		tag(MINECRAFT_MUSIC_DISCS)
				.add(VTMusicDisc.MAN_MUSIC_DISC.get());

		tag(EMPTY_THINGS)
				.add(VTItems.EMPTY_INGOT.get())
				.add(VTItems.EMPTY_NUGGET.get())
				.add(VTBlocks.EMPTY_INGOT_BLOCK.get().asItem())
				.add(VTItems.EMPTY_SHARD.get())
				.add(VTItems.EMPTY_SMITHING_TEMPLATE.get())
				.add(VTItems.EMPTY_STICK.get())
				.add(VTItems.EMPTY_PLATE.get());

		tag(SMITHING_TEMPLATES)
				.addTag(MINECRAFT_TRIM_TEMPLATES)
				.add(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE)
				.add(VTItems.EMPTY_SMITHING_TEMPLATE.get());

		tag(VTTags.CAN_BREAK_VOID_BEDROCK)
				.add(Items.NETHERITE_PICKAXE);

		tag(VTTags.WORLD_INTERACTION_JEI_CATALYST)
				.addTag(VTTags.CAN_BREAK_VOID_BEDROCK)
				.add(VTBlocks.VOID_BEDROCK.get().asItem());

		// 与方块同名的标签直接复制, 保证两侧内容一致
		copy(VTBlockTagsProvider.FORGE_GLASS, FORGE_GLASS);
		copy(VTBlockTagsProvider.FORGE_STONE, FORGE_STONE);
		copy(VTBlockTagsProvider.FORGE_STORAGE_BLOCKS, FORGE_STORAGE_BLOCKS);
		copy(VTBlockTagsProvider.MINECRAFT_LEAVES, MINECRAFT_LEAVES);
		copy(VTBlockTagsProvider.MINECRAFT_LOGS, MINECRAFT_LOGS);
		copy(VTBlockTagsProvider.MINECRAFT_PLANKS, MINECRAFT_PLANKS);
		copy(VTBlockTagsProvider.MINECRAFT_STONE_BRICKS, MINECRAFT_STONE_BRICKS);
		copy(VTBlockTagsProvider.TREE_LOGS, TREE_LOGS);
	}
}
