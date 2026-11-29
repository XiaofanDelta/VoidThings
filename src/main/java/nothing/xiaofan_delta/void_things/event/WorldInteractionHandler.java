package nothing.xiaofan_delta.void_things.event;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import nothing.xiaofan_delta.void_things.VoidThings;
import nothing.xiaofan_delta.void_things.common.recipe.world_interaction.WorldInteractionInput;
import nothing.xiaofan_delta.void_things.common.recipe.world_interaction.WorldInteractionRecipe;
import nothing.xiaofan_delta.void_things.common.recipe.world_interaction.WorldInteractionTrigger;
import nothing.xiaofan_delta.void_things.common.register.VTRecipes;

import java.util.Comparator;
import java.util.List;

/**
 * 世界交互分发: 按配方执行左键 / 右键交互.
 */
@Mod.EventBusSubscriber(modid = VoidThings.MODID)
public final class WorldInteractionHandler {
	private WorldInteractionHandler() {
	}

	@SubscribeEvent
	public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
		// 按住左键只处理第一次 START, 避免每 tick 重复触发
		if (event.getAction() != PlayerInteractEvent.LeftClickBlock.Action.START) {
			return;
		}

		if (handle(event, WorldInteractionTrigger.LEFT_CLICK)) {
			event.setCanceled(true);
			event.setUseBlock(Event.Result.DENY);
			event.setUseItem(Event.Result.DENY);
		}
	}

	@SubscribeEvent
	public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
		// 只处理主手, 避免副手重复触发
		if (event.getHand() != InteractionHand.MAIN_HAND) {
			return;
		}

		if (handle(event, WorldInteractionTrigger.RIGHT_CLICK)) {
			event.setCanceled(true);
			event.setUseBlock(Event.Result.DENY);
			event.setUseItem(Event.Result.DENY);
		}
	}

	private static boolean handle(PlayerInteractEvent event, WorldInteractionTrigger trigger) {
		Level level = event.getLevel();
		if (level.isClientSide()) {
			return false;
		}

		Player player = event.getEntity();
		BlockPos pos = event.getPos();
		InteractionHand hand = event.getHand();
		ItemStack tool = player.getItemInHand(hand);
		BlockState target = level.getBlockState(pos);

		List<WorldInteractionRecipe> recipes = level.getRecipeManager()
				.getAllRecipesFor(VTRecipes.WORLD_INTERACTION_TYPE.get());
		WorldInteractionInput input = new WorldInteractionInput(tool, target);

		WorldInteractionRecipe match = recipes.stream()
				.filter((recipe) -> recipe.getTrigger() == trigger)
				.filter((recipe) -> recipe.matches(input, level))
				.sorted(Comparator.comparing((WorldInteractionRecipe recipe) -> recipe.getId().toString()))
				.findFirst()
				.orElse(null);
		if (match == null) {
			return false;
		}

		execute(level, pos, player, hand, tool, match);
		return true;
	}

	private static void execute(
			Level level,
			BlockPos pos,
			Player player,
			InteractionHand hand,
			ItemStack tool,
			WorldInteractionRecipe recipe
	) {
		Block outputBlock = recipe.getOutputBlock();
		if (outputBlock != null) {
			level.setBlockAndUpdate(pos, outputBlock.defaultBlockState());
		}

		if (!recipe.getOutputItem().isEmpty()) {
			Block.popResource(level, pos.above(), recipe.getOutputItem().copy());
		}

		if (recipe.getToolDamage() > 0 && !player.getAbilities().instabuild) {
			tool.hurtAndBreak(recipe.getToolDamage(), player, (entity) -> entity.broadcastBreakEvent(hand));
		}

		if (recipe.hasSound()) {
			SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(recipe.getSound());
			if (sound != null) {
				level.playSound(null, pos, sound, SoundSource.BLOCKS, 1.0F, 1.0F);
			}
		}

		if (recipe.hasParticle() && level instanceof ServerLevel serverLevel) {
			ParticleType<?> particleType = ForgeRegistries.PARTICLE_TYPES.getValue(recipe.getParticle());
			if (particleType instanceof SimpleParticleType simpleParticle) {
				serverLevel.sendParticles(
						simpleParticle,
						pos.getX() + 0.5D,
						pos.getY() + 0.5D,
						pos.getZ() + 0.5D,
						recipe.getParticleCount(),
						recipe.getParticleSpread(),
						recipe.getParticleSpread(),
						recipe.getParticleSpread(),
						0.1D
				);
			} else if (particleType != null) {
				VoidThings.LOGGER.warn(
						"Unsupported particle type for world interaction: {}",
						recipe.getParticle()
				);
			}
		}
	}
}
