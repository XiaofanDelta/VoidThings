package nothing.xiaofan_delta.void_things.common.recipe.world_interaction;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

/**
 * 世界交互配方的匹配上下文: 手持物品 + 被点击的方块状态.
 * <p>
 * 该容器只为满足 {@link net.minecraft.world.item.crafting.Recipe} 的泛型约束, 不保存任何物品.
 */
public class WorldInteractionInput implements Container {
	private final ItemStack tool;
	private final BlockState target;

	public WorldInteractionInput(ItemStack tool, BlockState target) {
		this.tool = tool;
		this.target = target;
	}

	public ItemStack getTool() {
		return tool;
	}

	public BlockState getTarget() {
		return target;
	}

	@Override
	public int getContainerSize() {
		return 0;
	}

	@Override
	public boolean isEmpty() {
		return true;
	}

	@Override
	public @NotNull ItemStack getItem(int slot) {
		return ItemStack.EMPTY;
	}

	@Override
	public @NotNull ItemStack removeItem(int slot, int amount) {
		return ItemStack.EMPTY;
	}

	@Override
	public @NotNull ItemStack removeItemNoUpdate(int slot) {
		return ItemStack.EMPTY;
	}

	@Override
	public void setItem(int slot, @NotNull ItemStack stack) {
	}

	@Override
	public void setChanged() {
	}

	@Override
	public boolean stillValid(@NotNull Player player) {
		return true;
	}

	@Override
	public void clearContent() {
	}
}
