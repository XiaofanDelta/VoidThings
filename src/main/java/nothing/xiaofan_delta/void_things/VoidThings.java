package nothing.xiaofan_delta.void_things;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import dev.celestiacraft.libs.register.NebulaRegistrate;
import org.slf4j.Logger;

import nothing.xiaofan_delta.void_things.common.register.VTBlocks;
import nothing.xiaofan_delta.void_things.common.register.VTCreativeTabs;
import nothing.xiaofan_delta.void_things.common.register.VTEffects;
import nothing.xiaofan_delta.void_things.common.register.VTFluids;
import nothing.xiaofan_delta.void_things.common.register.VTItems;
import nothing.xiaofan_delta.void_things.common.register.VTMusicDisc;
import nothing.xiaofan_delta.void_things.common.register.VTRecipes;
import nothing.xiaofan_delta.void_things.config.CommonConfig;
import nothing.xiaofan_delta.void_things.datagen.language.LanguageGenerate;

@Mod(VoidThings.MODID)
public class VoidThings {
	public static final String MODID = "void_things";
	public static final String NAME = "Void Things";
	public static final Logger LOGGER = LogUtils.getLogger();
	public static final NebulaRegistrate REGISTRATE = NebulaRegistrate.create(MODID);

	// 获取模组资源路径
	public static ResourceLocation loadResource(String path) {
		return ResourceLocation.fromNamespaceAndPath(MODID, path);
	}

	// 获取 GUI 纹理路径
	public static ResourceLocation loadGui(String path) {
		return loadResource("textures/gui/%s.png".formatted(path));
	}

	// 记录注册日志
	public static void registerLog(String registerType) {
		LOGGER.info("[{}] Registered {}", NAME, registerType);
	}

	public VoidThings(FMLJavaModLoadingContext context) {
		IEventBus modEventBus = context.getModEventBus();

		// Registrate 入口
		REGISTRATE.registerEventListeners(modEventBus);

		// 注册模块
		VTCreativeTabs.register();
		VTBlocks.register();
		VTItems.register();
		VTFluids.register();
		VTMusicDisc.register();
		VTRecipes.register();
		VTEffects.register();
		LanguageGenerate.addEnglish();

		// 注册事件监听
		modEventBus.addListener(this::commonSetup);
		modEventBus.addListener(this::addCreative);

		// 注册通用事件总线
		MinecraftForge.EVENT_BUS.register(this);

		// 注册配置文件
		context.registerConfig(ModConfig.Type.COMMON, CommonConfig.SPEC);
	}

	// 通用初始化 (FMLCommonSetupEvent)
	private void commonSetup(final FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			LOGGER.info("[{}] Common setup complete", NAME);
		});
	}

	// 添加水桶等非默认标签页内容
	private void addCreative(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey().equals(VTCreativeTabs.getTabKey())) {
			VTFluids.WATER.getBucket().ifPresent(event::accept);
		}
	}

	// 服务端事件 (@SubscribeEvent)
	@SubscribeEvent
	public void onServerStarting(ServerStartingEvent event) {
		LOGGER.info("[{}] Server opened", NAME);
	}

	// 客户端事件 (@EventBusSubscriber)
	@Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class ClientModEvents {
		@SubscribeEvent
		public static void onClientSetup(FMLClientSetupEvent event) {
			LOGGER.info("[{}] Client setup complete", NAME);
		}
	}
}
