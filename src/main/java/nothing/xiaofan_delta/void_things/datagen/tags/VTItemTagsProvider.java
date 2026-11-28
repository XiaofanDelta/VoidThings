package nothing.xiaofan_delta.void_things.datagen.tags;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import nothing.xiaofan_delta.void_things.VoidThings;
import nothing.xiaofan_delta.void_things.common.register.VTItems;

import java.util.concurrent.CompletableFuture;

/**
 * 物品标签生成.
 * <p>
 * 与方块同名的 Forge 标签 (玻璃 / 石头 / 存储块) 直接从 {@link VTBlockTagsProvider} 复制,
 * 其余物品标签单独声明.
 */
public class VTItemTagsProvider extends ItemTagsProvider {
	public static final TagKey<Item> FORGE_GLASS = forgeTag("glass");
	public static final TagKey<Item> FORGE_STONE = forgeTag("stone");
	public static final TagKey<Item> FORGE_STORAGE_BLOCKS = forgeTag("storage_blocks");
	public static final TagKey<Item> FORGE_EGGS = forgeTag("eggs");
	public static final TagKey<Item> FORGE_INGOTS = forgeTag("ingots");
	public static final TagKey<Item> FORGE_NUGGETS = forgeTag("nuggets");
	public static final TagKey<Item> FORGE_PLATES = forgeTag("plates");
	public static final TagKey<Item> FORGE_RODS = forgeTag("rods");

	public VTItemTagsProvider(
			PackOutput output,
			CompletableFuture<HolderLookup.Provider> lookupProvider,
			CompletableFuture<TagsProvider.TagLookup<Block>> blockTags,
			ExistingFileHelper existingFileHelper
	) {
		super(output, lookupProvider, blockTags, VoidThings.MODID, existingFileHelper);
	}

	private static TagKey<Item> forgeTag(String path) {
		return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("forge", path));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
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

		// 与方块同名的标签直接复制, 保证两侧内容一致
		copy(VTBlockTagsProvider.FORGE_GLASS, FORGE_GLASS);
		copy(VTBlockTagsProvider.FORGE_STONE, FORGE_STONE);
		copy(VTBlockTagsProvider.FORGE_STORAGE_BLOCKS, FORGE_STORAGE_BLOCKS);
	}
}
