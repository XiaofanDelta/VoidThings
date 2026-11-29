package nothing.xiaofan_delta.void_things.common.register;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import nothing.xiaofan_delta.void_things.VoidThings;

/**
 * 模组自定义物品标签.
 */
public final class VTTags {
	public static final TagKey<Item> CAN_BREAK_VOID_BEDROCK =
			itemTag("can_break_void_bedrock");
	public static final TagKey<Item> WORLD_INTERACTION_JEI_CATALYST =
			itemTag("world_interaction_jei_catalyst");

	private VTTags() {
	}

	private static TagKey<Item> itemTag(String path) {
		return TagKey.create(Registries.ITEM, VoidThings.loadResource(path));
	}
}
