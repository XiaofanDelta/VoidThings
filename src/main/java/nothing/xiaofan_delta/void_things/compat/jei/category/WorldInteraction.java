package nothing.xiaofan_delta.void_things.compat.jei.category;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

import nothing.xiaofan_delta.void_things.VoidThings;
import nothing.xiaofan_delta.void_things.common.recipe.world_interaction.WorldInteractionRecipe;
import nothing.xiaofan_delta.void_things.common.recipe.world_interaction.WorldInteractionTrigger;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;

public class WorldInteraction implements IRecipeCategory<WorldInteractionRecipe> {
	public static final RecipeType<WorldInteractionRecipe> RECIPE_TYPE =
			RecipeType.create(VoidThings.MODID, "world_interaction", WorldInteractionRecipe.class);

	private static final ResourceLocation GUI_TEXTURE =
			VoidThings.loadGui("world_interaction");

	// 背景尺寸
	private static final int GUI_U = 1;
	private static final int GUI_V = 1;
	private static final int GUI_WIDTH = 128;
	private static final int GUI_HEIGHT = 101;

	// 右上角的左键 / 右键图标, 覆盖绘制在背景内置图标上
	private static final int LEFT_ICON_X = 29;
	private static final int LEFT_ICON_Y = 20;
	private static final int LEFT_ICON_U = 130;
	private static final int LEFT_ICON_V = 1;
	private static final int LEFT_ICON_WIDTH = 18;
	private static final int LEFT_ICON_HEIGHT = 18;

	private static final int RIGHT_ICON_X = 29;
	private static final int RIGHT_ICON_Y = 20;
	private static final int RIGHT_ICON_U = 130;
	private static final int RIGHT_ICON_V = 20;
	private static final int RIGHT_ICON_WIDTH = 18;
	private static final int RIGHT_ICON_HEIGHT = 18;

	private final IDrawable background;
	private final IDrawable icon;
	private final IDrawable leftClickIcon;
	private final IDrawable rightClickIcon;
	private final Component title;

	public WorldInteraction(IGuiHelper guiHelper) {
		// 背景纹理, UV 从 (1, 1) 开始
		// createDrawable 默认将图片看做 256 * 256 绘制
		this.background = guiHelper.createDrawable(GUI_TEXTURE, GUI_U, GUI_V, GUI_WIDTH, GUI_HEIGHT);

		// 点击图标, 按配方的 trigger 绘制
		this.leftClickIcon = guiHelper.createDrawable(GUI_TEXTURE,
				LEFT_ICON_U, LEFT_ICON_V, LEFT_ICON_WIDTH, LEFT_ICON_HEIGHT);
		this.rightClickIcon = guiHelper.createDrawable(GUI_TEXTURE,
				RIGHT_ICON_U, RIGHT_ICON_V, RIGHT_ICON_WIDTH, RIGHT_ICON_HEIGHT);

		// 图标
		// 如果图片是 16 * 16
		this.icon = guiHelper
				.drawableBuilder(VoidThings.loadGui("world_interaction_icon"), 0, 0, 16, 16)
				.setTextureSize(16, 16)
				.build();

		this.title = Component.translatable("jei.void_things.world_interaction");
	}

	@Override
	public @NotNull RecipeType<WorldInteractionRecipe> getRecipeType() {
		return RECIPE_TYPE;
	}

	@Override
	public @NotNull Component getTitle() {
		return title;
	}

	@Override
	public int getWidth() {
		return GUI_WIDTH;
	}

	@Override
	public int getHeight() {
		return GUI_HEIGHT;
	}

	@Override
	public IDrawable getIcon() {
		return icon;
	}

	@Override
	public void setRecipe(@NotNull IRecipeLayoutBuilder builder, WorldInteractionRecipe recipe, @NotNull IFocusGroup focuses) {
		// 工具槽, 标签里可能有多件工具, JEI 会轮播
		ItemStack[] tools = recipe.getTool().getItems();
		if (tools.length > 0) {
			builder.addSlot(RecipeIngredientRole.CATALYST, 47, 11)
					.addItemStacks(Arrays.asList(tools));
		}

		// 方块输入槽
		builder.addSlot(RecipeIngredientRole.INPUT, 15, 45)
				.addItemStack(new ItemStack(recipe.getTarget()));

		// 方块输出槽
		Block outputBlock = recipe.getOutputBlock();
		if (outputBlock != null) {
			builder.addSlot(RecipeIngredientRole.OUTPUT, 97, 45)
					.addItemStack(new ItemStack(outputBlock));
		}

		// 物品输出槽
		if (!recipe.getOutputItem().isEmpty()) {
			builder.addSlot(RecipeIngredientRole.OUTPUT, 56, 74)
					.addItemStack(recipe.getOutputItem());
		}
	}

	@Override
	public void draw(@NotNull WorldInteractionRecipe recipe, @NotNull IRecipeSlotsView slotsView, @NotNull GuiGraphics graphics,
	                 double mouseX, double mouseY) {
		// 背景
		background.draw(graphics);

		// 用右上角的图标覆盖背景内置图标, 右键配方只换这一个图标
		if (recipe.getTrigger() == WorldInteractionTrigger.RIGHT_CLICK) {
			rightClickIcon.draw(graphics, RIGHT_ICON_X, RIGHT_ICON_Y);
		} else {
			leftClickIcon.draw(graphics, LEFT_ICON_X, LEFT_ICON_Y);
		}
	}
}