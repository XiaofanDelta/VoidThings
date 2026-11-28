package nothing.xiaofan_delta.void_things.compat.jei.category;

import mezz.jei.api.constants.VanillaTypes;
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

import nothing.xiaofan_delta.void_things.VoidThings;
import nothing.xiaofan_delta.void_things.common.register.VTItems;
import nothing.xiaofan_delta.void_things.common.recipe.left_click.LeftClickRecipe;
import org.jetbrains.annotations.NotNull;

public class WorldInteraction implements IRecipeCategory<LeftClickRecipe> {
	public static final RecipeType<LeftClickRecipe> RECIPE_TYPE =
			RecipeType.create(VoidThings.MODID, "world_interaction", LeftClickRecipe.class);

	private static final ResourceLocation GUI_TEXTURE =
			VoidThings.loadGui("block_left_click");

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
		this.background = guiHelper.createDrawable(GUI_TEXTURE, GUI_U, GUI_V, GUI_WIDTH, GUI_HEIGHT);

		// 点击图标, 按配方的 trigger 绘制
		this.leftClickIcon = guiHelper.createDrawable(GUI_TEXTURE,
				LEFT_ICON_U, LEFT_ICON_V, LEFT_ICON_WIDTH, LEFT_ICON_HEIGHT);
		this.rightClickIcon = guiHelper.createDrawable(GUI_TEXTURE,
				RIGHT_ICON_U, RIGHT_ICON_V, RIGHT_ICON_WIDTH, RIGHT_ICON_HEIGHT);

		// 图标: 无之碎片
		this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK,
				new ItemStack(VTItems.EMPTY_SHARD.get()));

		this.title = Component.translatable("jei.void_things.left_click");
	}

	@Override
	public @NotNull RecipeType<LeftClickRecipe> getRecipeType() {
		return RECIPE_TYPE;
	}

	@Override
	public @NotNull Component getTitle() {
		return title;
	}

	@SuppressWarnings({"removal"})
	@Override
	public IDrawable getBackground() {
		return background;
	}

	@Override
	public IDrawable getIcon() {
		return icon;
	}

	@Override
	public void setRecipe(IRecipeLayoutBuilder builder, LeftClickRecipe recipe, @NotNull IFocusGroup focuses) {
		// 工具槽
		builder.addSlot(RecipeIngredientRole.CATALYST, 47, 11)
				.addItemStack(recipe.getTool());

		// 方块输入槽
		builder.addSlot(RecipeIngredientRole.INPUT, 15, 45)
				.addItemStack(recipe.getInputBlock());

		// 方块输出槽
		builder.addSlot(RecipeIngredientRole.OUTPUT, 97, 45)
				.addItemStack(recipe.getOutputBlock());

		// 物品输出槽
		builder.addSlot(RecipeIngredientRole.OUTPUT, 56, 74)
				.addItemStack(recipe.getResultItem());
	}

	@Override
	public void draw(@NotNull LeftClickRecipe recipe, @NotNull IRecipeSlotsView slotsView, @NotNull GuiGraphics graphics,
	                 double mouseX, double mouseY) {
		// 用右上角的图标覆盖背景内置图标, 右键配方只换这一个图标
		if (LeftClickRecipe.RIGHT_CLICK.equals(recipe.getTrigger())) {
			rightClickIcon.draw(graphics, RIGHT_ICON_X, RIGHT_ICON_Y);
		} else {
			leftClickIcon.draw(graphics, LEFT_ICON_X, LEFT_ICON_Y);
		}
	}
}