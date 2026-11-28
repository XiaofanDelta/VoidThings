package nothing.xiaofan_delta.void_things.utils;

import net.minecraft.ResourceLocationException;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.versions.forge.ForgeVersion;
import dev.celestiacraft.libs.NebulaLibs;

public final class NamespaceUtils {
	/**
	 * Minecraft 原版命名空间
	 *
	 */
	public static final String MINECRAFT = ResourceLocation.DEFAULT_NAMESPACE;

	/**
	 * Minecraft 原版展示名称
	 *
	 */
	public static final String MINECRAFT_DISPLAY_NAME = "Minecraft";

	/**
	 * Minecraft 原版命名空间
	 * 用于特殊语义语境
	 */
	public static final String VANILLA = MINECRAFT;

	/**
	 * Forge 命名空间
	 * <p>
	 * 之后 Forge 结构如果变动, 这里应该考虑更改为字面量
	 */
	public static final String FORGE = ForgeVersion.MOD_ID;

	/**
	 * Nebula Libs 命名空间
	 *
	 */
	public static final String NEBULA_LIBS = NebulaLibs.MODID;

	private NamespaceUtils() {
	}

	/**
	 * 构建 {@code minecraft:} 命名空间下的资源位置。
	 * <p>
	 * 等价于 {@code ResourceLocation.withDefaultNamespace(path)}。
	 * @param path 不含命名空间的路径
	 * @return 对应的 {@link ResourceLocation}
	 * @throws ResourceLocationException 当 path 含非法字符时
	 */
	public static ResourceLocation minecraft(String path) {
		return ResourceLocation.withDefaultNamespace(path);
	}

	/**
	 * 构建 {@code forge:} 命名空间下的资源位置。
	 *
	 * @param path 不含命名空间的路径
	 * @return 对应的 {@link ResourceLocation}
	 * @throws ResourceLocationException 当 path 含非法字符时
	 */
	public static ResourceLocation forge(String path) {
		return ResourceLocation.fromNamespaceAndPath(FORGE, path);
	}

	/**
	 * 构建 {@code nebula_libs:} 命名空间下的资源位置。
	 *
	 * @param path 不含命名空间的路径
	 * @return 对应的 {@link ResourceLocation}
	 * @throws ResourceLocationException 当 path 含非法字符时
	 */
	public static ResourceLocation nebulaLibs(String path) {
		return ResourceLocation.fromNamespaceAndPath(NEBULA_LIBS, path);
	}
}
