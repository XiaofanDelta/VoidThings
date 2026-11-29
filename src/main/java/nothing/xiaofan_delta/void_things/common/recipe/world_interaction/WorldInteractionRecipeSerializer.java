package nothing.xiaofan_delta.void_things.common.recipe.world_interaction;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * 世界交互配方的 JSON / 网络序列化.
 * <p>
 * 数据包字段: {@code trigger}, {@code target} 必填; {@code tool}、{@code output_block}、
 * {@code output_item}、{@code tool_damage}、{@code sound}、{@code particles} 选填.
 */
public class WorldInteractionRecipeSerializer implements RecipeSerializer<WorldInteractionRecipe> {
	public static final WorldInteractionRecipeSerializer INSTANCE = new WorldInteractionRecipeSerializer();

	private WorldInteractionRecipeSerializer() {
	}

	@Override
	public @NotNull WorldInteractionRecipe fromJson(@NotNull ResourceLocation recipeId, @NotNull JsonObject json) {
		WorldInteractionTrigger trigger = WorldInteractionTrigger.fromId(GsonHelper.getAsString(json, "trigger"));

		Ingredient tool = json.has("tool")
				? Ingredient.fromJson(GsonHelper.getNonNull(json, "tool"))
				: Ingredient.EMPTY;

		Block target = readBlock(GsonHelper.getAsString(json, "target"), "target");

		Block outputBlock = json.has("output_block")
				? readBlock(GsonHelper.getAsString(json, "output_block"), "output_block")
				: null;

		ItemStack outputItem = json.has("output_item")
				? CraftingHelper.getItemStack(GsonHelper.getAsJsonObject(json, "output_item"), true)
				: ItemStack.EMPTY;
		if (json.has("output_item") && outputItem.getCount() <= 0) {
			throw new JsonSyntaxException("'output_item' count must be positive");
		}

		int toolDamage = GsonHelper.getAsInt(json, "tool_damage", 0);
		if (toolDamage < 0) {
			throw new JsonSyntaxException("'tool_damage' must not be negative");
		}

		ResourceLocation sound = json.has("sound")
				? readResourceLocation(GsonHelper.getAsString(json, "sound"), "sound")
				: null;

		ResourceLocation particle = null;
		int particleCount = 0;
		double particleSpread = 0.0D;
		if (json.has("particles")) {
			JsonObject particles = GsonHelper.getAsJsonObject(json, "particles");
			particle = readResourceLocation(GsonHelper.getAsString(particles, "type"), "particles.type");
			particleCount = GsonHelper.getAsInt(particles, "count", 10);
			particleSpread = GsonHelper.getAsDouble(particles, "spread", 0.25D);
			if (particleCount <= 0) {
				throw new JsonSyntaxException("'particles.count' must be positive");
			}
			if (particleSpread < 0.0D) {
				throw new JsonSyntaxException("'particles.spread' must not be negative");
			}
		}

		return new WorldInteractionRecipe(
				recipeId,
				trigger,
				tool,
				target,
				outputBlock,
				outputItem,
				toolDamage,
				sound,
				particle,
				particleCount,
				particleSpread
		);
	}

	@Override
	public @NotNull WorldInteractionRecipe fromNetwork(@NotNull ResourceLocation recipeId, @NotNull FriendlyByteBuf buffer) {
		WorldInteractionTrigger trigger = WorldInteractionTrigger.fromId(buffer.readUtf());
		Ingredient tool = Ingredient.fromNetwork(buffer);
		Block target = readBlock(buffer.readResourceLocation(), "target");
		Block outputBlock = buffer.readBoolean()
				? readBlock(buffer.readResourceLocation(), "output_block")
				: null;
		ItemStack outputItem = buffer.readItem();
		int toolDamage = buffer.readVarInt();
		ResourceLocation sound = buffer.readBoolean() ? buffer.readResourceLocation() : null;
		ResourceLocation particle = buffer.readBoolean() ? buffer.readResourceLocation() : null;
		int particleCount = buffer.readVarInt();
		double particleSpread = buffer.readDouble();

		return new WorldInteractionRecipe(
				recipeId,
				trigger,
				tool,
				target,
				outputBlock,
				outputItem,
				toolDamage,
				sound,
				particle,
				particleCount,
				particleSpread
		);
	}

	@Override
	public void toNetwork(@NotNull FriendlyByteBuf buffer, @NotNull WorldInteractionRecipe recipe) {
		buffer.writeUtf(recipe.getTrigger().getId());
		recipe.getTool().toNetwork(buffer);
		buffer.writeResourceLocation(Objects.requireNonNull(ForgeRegistries.BLOCKS.getKey(recipe.getTarget())));
		buffer.writeBoolean(recipe.hasOutputBlock());
		if (recipe.hasOutputBlock()) {
			buffer.writeResourceLocation(Objects.requireNonNull(
					ForgeRegistries.BLOCKS.getKey(recipe.getOutputBlock())
			));
		}
		buffer.writeItem(recipe.getOutputItem());
		buffer.writeVarInt(recipe.getToolDamage());
		buffer.writeBoolean(recipe.hasSound());
		if (recipe.hasSound()) {
			buffer.writeResourceLocation(recipe.getSound());
		}
		buffer.writeBoolean(recipe.hasParticle());
		if (recipe.hasParticle()) {
			buffer.writeResourceLocation(recipe.getParticle());
		}
		buffer.writeVarInt(recipe.getParticleCount());
		buffer.writeDouble(recipe.getParticleSpread());
	}

	private static Block readBlock(String value, String field) {
		return readBlock(readResourceLocation(value, field), field);
	}

	private static Block readBlock(ResourceLocation id, String field) {
		Block block = ForgeRegistries.BLOCKS.getValue(id);
		if (block == null) {
			throw new JsonSyntaxException("Unknown block for '" + field + "': " + id);
		}
		return block;
	}

	private static ResourceLocation readResourceLocation(String value, String field) {
		ResourceLocation location = ResourceLocation.tryParse(value);
		if (location == null) {
			throw new JsonSyntaxException("Invalid resource location for '" + field + "': " + value);
		}
		return location;
	}
}
