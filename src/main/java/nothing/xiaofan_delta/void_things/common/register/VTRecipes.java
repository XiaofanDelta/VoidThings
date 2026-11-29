package nothing.xiaofan_delta.void_things.common.register;

import com.tterrag.registrate.util.entry.RegistryEntry;
import net.minecraft.core.registries.Registries;
import nothing.xiaofan_delta.void_things.VoidThings;
import nothing.xiaofan_delta.void_things.common.recipe.world_interaction.WorldInteractionRecipeSerializer;
import nothing.xiaofan_delta.void_things.common.recipe.world_interaction.WorldInteractionRecipeType;

/**
 * 配方类型与序列化器注册.
 */
public final class VTRecipes {
	public static final RegistryEntry<WorldInteractionRecipeType> WORLD_INTERACTION_TYPE;
	public static final RegistryEntry<WorldInteractionRecipeSerializer> WORLD_INTERACTION_SERIALIZER;

	static {
		WORLD_INTERACTION_TYPE = VoidThings.REGISTRATE.simple(
				"world_interaction",
				Registries.RECIPE_TYPE,
				() -> WorldInteractionRecipeType.INSTANCE
		);

		WORLD_INTERACTION_SERIALIZER = VoidThings.REGISTRATE.simple(
				"world_interaction",
				Registries.RECIPE_SERIALIZER,
				() -> WorldInteractionRecipeSerializer.INSTANCE
		);
	}

	private VTRecipes() {
	}

	public static void register() {
		VoidThings.registerLog("recipe types");
	}
}
