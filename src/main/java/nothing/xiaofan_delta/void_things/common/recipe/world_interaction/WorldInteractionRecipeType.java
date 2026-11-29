package nothing.xiaofan_delta.void_things.common.recipe.world_interaction;

import net.minecraft.world.item.crafting.RecipeType;

/**
 * 世界交互配方类型. 实例在注册阶段交由 Registrate 注册.
 */
public class WorldInteractionRecipeType implements RecipeType<WorldInteractionRecipe> {
	public static final WorldInteractionRecipeType INSTANCE = new WorldInteractionRecipeType();

	private WorldInteractionRecipeType() {
	}
}
