package nothing.xiaofan_delta.void_things.common.recipe.world_interaction;

import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 世界交互配方: 手持工具对目标方块执行左键 / 右键时触发.
 * <p>
 * 触发方式由 {@link #getTrigger()} 区分, 匹配时只校验工具与目标方块, 触发方式由事件处理器筛选.
 */
public class WorldInteractionRecipe implements Recipe<WorldInteractionInput> {
	private final ResourceLocation recipeId;
	private final WorldInteractionTrigger trigger;
	private final Ingredient tool;
	private final Block target;
	@Nullable
	private final Block outputBlock;
	private final ItemStack outputItem;
	private final int toolDamage;
	@Nullable
	private final ResourceLocation sound;
	@Nullable
	private final ResourceLocation particle;
	private final int particleCount;
	private final double particleSpread;

	public WorldInteractionRecipe(
			ResourceLocation recipeId,
			WorldInteractionTrigger trigger,
			Ingredient tool,
			Block target,
			@Nullable Block outputBlock,
			ItemStack outputItem,
			int toolDamage,
			@Nullable ResourceLocation sound,
			@Nullable ResourceLocation particle,
			int particleCount,
			double particleSpread
	) {
		this.recipeId = recipeId;
		this.trigger = trigger;
		this.tool = tool;
		this.target = target;
		this.outputBlock = outputBlock;
		this.outputItem = outputItem;
		this.toolDamage = toolDamage;
		this.sound = sound;
		this.particle = particle;
		this.particleCount = particleCount;
		this.particleSpread = particleSpread;
	}

	@Override
	public boolean matches(@NotNull WorldInteractionInput input, @NotNull Level level) {
		if (!input.getTarget().is(target)) {
			return false;
		}
		return tool.isEmpty() || tool.test(input.getTool());
	}

	@Override
	public @NotNull ItemStack assemble(@NotNull WorldInteractionInput input, @NotNull RegistryAccess registryAccess) {
		return outputItem.copy();
	}

	@Override
	public boolean canCraftInDimensions(int width, int height) {
		return true;
	}

	@Override
	public @NotNull ItemStack getResultItem(@NotNull RegistryAccess registryAccess) {
		return outputItem.copy();
	}

	@Override
	public @NotNull ResourceLocation getId() {
		return recipeId;
	}

	@Override
	public @NotNull RecipeSerializer<?> getSerializer() {
		return WorldInteractionRecipeSerializer.INSTANCE;
	}

	@Override
	public @NotNull RecipeType<?> getType() {
		return WorldInteractionRecipeType.INSTANCE;
	}

	public WorldInteractionTrigger getTrigger() {
		return trigger;
	}

	public Ingredient getTool() {
		return tool;
	}

	public Block getTarget() {
		return target;
	}

	public boolean hasOutputBlock() {
		return outputBlock != null;
	}

	@Nullable
	public Block getOutputBlock() {
		return outputBlock;
	}

	public ItemStack getOutputItem() {
		return outputItem;
	}

	public int getToolDamage() {
		return toolDamage;
	}

	public boolean hasSound() {
		return sound != null;
	}

	@Nullable
	public ResourceLocation getSound() {
		return sound;
	}

	public boolean hasParticle() {
		return particle != null;
	}

	@Nullable
	public ResourceLocation getParticle() {
		return particle;
	}

	public int getParticleCount() {
		return particleCount;
	}

	public double getParticleSpread() {
		return particleSpread;
	}
}
