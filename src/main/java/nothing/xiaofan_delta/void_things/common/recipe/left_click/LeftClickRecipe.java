package nothing.xiaofan_delta.void_things.common.recipe.left_click;

import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class LeftClickRecipe implements Recipe<Container> {
	public static final String LEFT_CLICK = "left_click";
	public static final String RIGHT_CLICK = "right_click";

	private final ResourceLocation recipeId;
	private final String trigger;        // 点击方式
	private final ItemStack tool;        // 工具
	private final ItemStack inputBlock;  // 输入方块
	private final ItemStack outputBlock; // 输出方块
	private final ItemStack resultItem;  // 掉落物

	public LeftClickRecipe(ResourceLocation recipeId, String trigger, ItemStack tool, ItemStack inputBlock,
	                       ItemStack outputBlock, ItemStack resultItem) {
		this.recipeId = recipeId;
		this.trigger = trigger;
		this.tool = tool;
		this.inputBlock = inputBlock;
		this.outputBlock = outputBlock;
		this.resultItem = resultItem;
	}

	// Getters
	public String getTrigger() { return trigger; }
	public ItemStack getTool() { return tool; }
	public ItemStack getInputBlock() { return inputBlock; }
	public ItemStack getOutputBlock() { return outputBlock; }
	public ItemStack getResultItem() { return resultItem; }

	// Recipe 方法
	@Override
	public @NotNull ResourceLocation getId() {
		return recipeId;
	}

	@Override
	public @NotNull RecipeSerializer<?> getSerializer() {
		return LeftClickRecipeSerializer.INSTANCE;
	}

	@Override
	public @NotNull RecipeType<?> getType() {
		return LeftClickRecipeType.INSTANCE;
	}

	/**
	 * 仅用于 JEI 显示.
	 *
	 * @param container 容器
	 * @param level 世界
	 * @return 始终 false
	 */
	@Override
	public boolean matches(@NotNull Container container, @NotNull Level level) {
		return false; // 仅用于 JEI 显示
	}

	/**
	 * 返回配方结果.
	 *
	 * @param container 容器
	 * @param registryAccess 注册表访问
	 * @return 结果副本
	 */
	@Override
	public @NotNull ItemStack assemble(@NotNull Container container, @NotNull RegistryAccess registryAccess) {
		return resultItem.copy();
	}

	/**
	 * 返回 JEI 展示结果.
	 *
	 * @param registryAccess 注册表访问
	 * @return 结果副本
	 */
	@Override
	public @NotNull ItemStack getResultItem(@NotNull RegistryAccess registryAccess) {
		return resultItem.copy();
	}

	@Override
	public boolean canCraftInDimensions(int width, int height) {
		return true;
	}
}