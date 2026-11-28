package nothing.xiaofan_delta.void_things.common.recipe.left_click;

import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.jetbrains.annotations.NotNull;

public class LeftClickRecipeSerializer implements RecipeSerializer<LeftClickRecipe> {
	public static final LeftClickRecipeSerializer INSTANCE = new LeftClickRecipeSerializer();

	@Override
	public @NotNull LeftClickRecipe fromJson(@NotNull ResourceLocation recipeId, @NotNull JsonObject json) {
		// 暂不实现 JSON 读取
		throw new UnsupportedOperationException("Data-driven not implemented yet");
	}

	@Override
	public LeftClickRecipe fromNetwork(@NotNull ResourceLocation recipeId, FriendlyByteBuf buffer) {
		String trigger = buffer.readUtf();
		ItemStack tool = buffer.readItem();
		ItemStack inputBlock = buffer.readItem();
		ItemStack outputBlock = buffer.readItem();
		ItemStack resultItem = buffer.readItem();
		return new LeftClickRecipe(recipeId, trigger, tool, inputBlock, outputBlock, resultItem);
	}

	@Override
	public void toNetwork(FriendlyByteBuf buffer, LeftClickRecipe recipe) {
		buffer.writeUtf(recipe.getTrigger());
		buffer.writeItemStack(recipe.getTool(), false);
		buffer.writeItemStack(recipe.getInputBlock(), false);
		buffer.writeItemStack(recipe.getOutputBlock(), false);
		buffer.writeItemStack(recipe.getResultItem(), false);
	}
}