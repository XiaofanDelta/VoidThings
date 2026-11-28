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

import java.util.concurrent.CompletableFuture;

/**
 * 方块标签生成.
 * <p>
 * 目前只声明 Forge 的通用方块标签; 标签常量同时供 {@link VTItemTagsProvider} 复制到物品侧.
 */
public class VTBlockTagsProvider extends BlockTagsProvider {
	public static final TagKey<Block> FORGE_GLASS = forgeTag("glass");
	public static final TagKey<Block> FORGE_STONE = forgeTag("stone");
	public static final TagKey<Block> FORGE_STORAGE_BLOCKS = forgeTag("storage_blocks");

	public VTBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, VoidThings.MODID, existingFileHelper);
	}

	private static TagKey<Block> forgeTag(String path) {
		return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("forge", path));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		tag(FORGE_GLASS)
				.add(VTBlocks.SAFETY_GLASS.get());
		tag(FORGE_STONE)
				.add(VTBlocks.BEDSTONE.get());
		tag(FORGE_STORAGE_BLOCKS)
				.add(VTBlocks.EMPTY_INGOT_BLOCK.get());
	}
}
