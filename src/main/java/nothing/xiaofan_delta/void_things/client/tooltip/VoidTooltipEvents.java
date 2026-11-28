package nothing.xiaofan_delta.void_things.client.tooltip;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.xiaofan_delta.void_things.VoidThings;
import nothing.xiaofan_delta.void_things.common.register.VTItems;

/**
 * tooltip
 */
@Mod.EventBusSubscriber(modid = VoidThings.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class VoidTooltipEvents {
	private VoidTooltipEvents() {
	}

	@SubscribeEvent
	public static void onItemTooltip(ItemTooltipEvent event) {
		Item bedrockShard = VTItems.BEDROCK_SHARD.get();
		if (!event.getItemStack().is(bedrockShard)) {
			return;
		}

		event.getToolTip().add(Component.translatable("item.void_things.bedrock_shard.desc"));
	}
}
