package nothing.xiaofan_delta.void_things.compat.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.tags.ITag;
import nothing.xiaofan_delta.void_things.VoidThings;
import nothing.xiaofan_delta.void_things.common.register.VTRecipes;
import nothing.xiaofan_delta.void_things.common.register.VTTags;
import nothing.xiaofan_delta.void_things.compat.jei.category.WorldInteraction;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

@JeiPlugin
public class VoidThingsJEIPlugin implements IModPlugin {
	public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(VoidThings.MODID, "jei_plugin");

	@Override
	public @NotNull ResourceLocation getPluginUid() {
		return ID;
	}

	@Override
	public void registerCategories(IRecipeCategoryRegistration registration) {
		IGuiHelper guiHelper = registration.getJeiHelpers().getGuiHelper();
		registration.addRecipeCategories(new WorldInteraction(guiHelper));
	}

	@Override
	public void registerRecipes(IRecipeRegistration registration) {
		// 注册默认工作台配方
		RecipeManager recipeManager = Objects.requireNonNull(Minecraft.getInstance().level).getRecipeManager();
		registration.addRecipes(
				RecipeTypes.CRAFTING,
				recipeManager.getAllRecipesFor(net.minecraft.world.item.crafting.RecipeType.CRAFTING)
						.stream()
						.filter((recipe) -> recipe.getId().getNamespace().equals(VoidThings.MODID))
						.toList()
		);

		// 世界交互配方
		registration.addRecipes(
				WorldInteraction.RECIPE_TYPE,
				recipeManager.getAllRecipesFor(VTRecipes.WORLD_INTERACTION_TYPE.get())
		);
	}

	@Override
	public void registerRecipeCatalysts(@NotNull IRecipeCatalystRegistration registration) {
		// 催化剂完全由物品标签控制, 整合包可通过 replace 整条替换
		ITag<Item> catalysts = Objects.requireNonNull(ForgeRegistries.ITEMS.tags())
				.getTag(VTTags.WORLD_INTERACTION_JEI_CATALYST);
		for (Item item : catalysts) {
			registration.addRecipeCatalyst(new ItemStack(item), WorldInteraction.RECIPE_TYPE);
		}
	}
}
