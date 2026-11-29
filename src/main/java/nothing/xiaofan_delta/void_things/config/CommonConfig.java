package nothing.xiaofan_delta.void_things.config;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import nothing.xiaofan_delta.void_things.VoidThings;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod.EventBusSubscriber(modid = VoidThings.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonConfig {
	private static final Logger LOGGER = LogUtils.getLogger();

	// 暗影残响
	public static ForgeConfigSpec.BooleanValue DARKNESS_ECHO_CLEAR_AT_DAY;
	public static ForgeConfigSpec.IntValue DARKNESS_ECHO_DURATION;

	public static final ForgeConfigSpec SPEC;

	static {
		ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

		// 暗影残响
		builder.comment("Darkness Echo effect settings").push("effect");
		DARKNESS_ECHO_CLEAR_AT_DAY = builder
				.comment("Remove Darkness Echo when it becomes day in natural dimensions")
				.define("darknessEchoClearAtDay", true);
		DARKNESS_ECHO_DURATION = builder
				.comment("Duration of Darkness Echo applied after a nightmare death, in ticks")
				.defineInRange("darknessEchoDuration", 6000, 20, 72000);
		builder.pop();

		SPEC = builder.build();
	}

	@SubscribeEvent
	static void onLoad(final ModConfigEvent event) {
		LOGGER.info("[{}] Config loaded", VoidThings.NAME);
	}
}