package nothing.xiaofan_delta.void_things.datagen.tags;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import nothing.xiaofan_delta.void_things.VoidThings;
import nothing.xiaofan_delta.void_things.common.register.VTBlocks;
import nothing.xiaofan_delta.void_things.utils.NamespaceUtils;

import java.util.concurrent.CompletableFuture;

/**
 * 方块标签生成.
 * <p>
 * 声明 Forge 的通用方块标签、原版方块标签, 以及本模组自己的标签;
 * 其中的标签常量同时供 {@link VTItemTagsProvider} 复制到物品侧.
 */
public class VTBlockTagsProvider extends BlockTagsProvider {
	public static final TagKey<Block> FORGE_GLASS = blockTag(NamespaceUtils.FORGE, "glass");
	public static final TagKey<Block> FORGE_STONE = blockTag(NamespaceUtils.FORGE, "stone");
	public static final TagKey<Block> FORGE_STORAGE_BLOCKS = blockTag(NamespaceUtils.FORGE, "storage_blocks");

	public static final TagKey<Block> MINECRAFT_LEAVES = blockTag(NamespaceUtils.MINECRAFT, "leaves");
	public static final TagKey<Block> MINECRAFT_LOGS = blockTag(NamespaceUtils.MINECRAFT, "logs");
	public static final TagKey<Block> MINECRAFT_PLANKS = blockTag(NamespaceUtils.MINECRAFT, "planks");
	public static final TagKey<Block> MINECRAFT_STONE_BRICKS = blockTag(NamespaceUtils.MINECRAFT, "stone_bricks");

	public static final TagKey<Block> TREE_LOGS = blockTag(VoidThings.MODID, "tree_logs");

	public VTBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, VoidThings.MODID, existingFileHelper);
	}

	private static TagKey<Block> blockTag(String namespace, String path) {
		return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(namespace, path));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		tag(FORGE_GLASS)
				.add(VTBlocks.SAFETY_GLASS.get());
		tag(FORGE_STONE)
				.add(VTBlocks.BEDSTONE.get());
		tag(FORGE_STORAGE_BLOCKS)
				.add(VTBlocks.EMPTY_INGOT_BLOCK.get());

		tag(MINECRAFT_LEAVES)
				.add(VTBlocks.TREE_LEAVES_RED.get())
				.add(VTBlocks.TREE_LEAVES_PURPLE.get())
				.add(VTBlocks.TREE_LEAVES_DARK_PURPLE.get());
		tag(MINECRAFT_LOGS)
				.add(VTBlocks.TREE_TRUNK.get())
				.add(VTBlocks.TREE_TRUNK_TOP.get())
				.add(VTBlocks.TREE_ROOT.get());
		tag(MINECRAFT_PLANKS)
				.add(VTBlocks.TREE_PLANKS.get());
		tag(MINECRAFT_STONE_BRICKS)
				.add(VTBlocks.BEDSTONE_BRICK.get());

		tag(TREE_LOGS)
				.add(VTBlocks.TREE_TRUNK.get())
				.add(VTBlocks.TREE_TRUNK_TOP.get())
				.add(VTBlocks.TREE_ROOT.get());
	}
}
