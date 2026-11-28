package nothing.xiaofan_delta.void_things.api.register.item;

import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SmithingTemplateItem;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/**
 * 可复用的锻造模板创建基类.
 * <p>
 * 命名空间由构造时传入的 mod id 决定, 不依赖任何具体模组常量, 可直接复制到其他工程使用.
 * <p>
 * 子类只需在构造器中传入自己的 mod id:
 * <pre>{@code
 * public final class MySmithingTemplateHelper extends AbstractSmithingTemplateHelper {
 *     public static final MySmithingTemplateHelper INSTANCE = new MySmithingTemplateHelper();
 *
 *     private MySmithingTemplateHelper() {
 *         super(MyMod.MODID);
 *     }
 * }
 * }</pre>
 */
public abstract class AbstractSmithingTemplateHelper {
	private final String modId;

	protected AbstractSmithingTemplateHelper(String modId) {
		this.modId = modId;
	}

	/**
	 * 生成翻译键.
	 *
	 * @param description 描述后缀
	 * @return 翻译键
	 */
	private String makeDescription(String description) {
		return Util.makeDescriptionId(
				"item",
				ResourceLocation.fromNamespaceAndPath(modId, description)
		);
	}

	/**
	 * 最简创建, 自动生成翻译键.
	 *
	 * @param templateId 模板 ID
	 * @param baseSlotIcon Base 槽位图标
	 * @param additionSlotIcon Addition 槽位图标
	 * @return 新的 SmithingTemplateItem
	 */
	public SmithingTemplateItem createSimple(String templateId, @NotNull ResourceLocation baseSlotIcon, @NotNull ResourceLocation additionSlotIcon) {
		return createSimple(templateId, List.of(baseSlotIcon), List.of(additionSlotIcon));
	}

	/**
	 * 最简创建, 自动生成翻译键, 支持多图标.
	 *
	 * @param templateId 模板 ID
	 * @param baseSlotIcons Base 槽位图标
	 * @param additionSlotIcons Addition 槽位图标
	 * @return 新的 SmithingTemplateItem
	 */
	public SmithingTemplateItem createSimple(String templateId, @NotNull List<ResourceLocation> baseSlotIcons, @NotNull List<ResourceLocation> additionSlotIcons) {
		String itemId = templateId + "_smithing_template";

		// 生成翻译键
		Component appliesTo = Component.translatable(makeDescription(itemId + ".applies_to"));
		Component ingredients = Component.translatable(makeDescription(itemId + ".ingredients"));
		Component title = Component.translatable(makeDescription(itemId));
		Component baseSlotDesc = Component.translatable(makeDescription(itemId + ".base_slot"));
		Component additionSlotDesc = Component.translatable(makeDescription(itemId + ".addition_slot"));

		return new SmithingTemplateItem(
				appliesTo,
				ingredients,
				title,
				baseSlotDesc,
				additionSlotDesc,
				baseSlotIcons,
				additionSlotIcons
		);
	}

	/**
	 * 完全自定义创建.
	 *
	 * @param appliesTo 可应用描述
	 * @param ingredients 原材料描述
	 * @param title 升级标题
	 * @param baseSlotDesc Base 槽描述
	 * @param additionSlotDesc Addition 槽描述
	 * @param baseSlotIcon Base 槽图标
	 * @param additionSlotIcon Addition 槽图标
	 * @return 新的 SmithingTemplateItem
	 */
	public SmithingTemplateItem createCustom(
			Component appliesTo,
			Component ingredients,
			Component title,
			Component baseSlotDesc,
			Component additionSlotDesc,
			ResourceLocation baseSlotIcon,
			ResourceLocation additionSlotIcon
	) {
		return new SmithingTemplateItem(
				appliesTo,
				ingredients,
				title,
				baseSlotDesc,
				additionSlotDesc,
				List.of(baseSlotIcon),
				List.of(additionSlotIcon)
		);
	}

	/**
	 * 获取升级标题翻译键.
	 *
	 * @param templateId 模板 ID
	 * @return 翻译键
	 */
	public String getTitleKey(String templateId) {
		return Util.makeDescriptionId("upgrade", ResourceLocation.fromNamespaceAndPath(modId, templateId));
	}

	/**
	 * 获取公共描述翻译键.
	 *
	 * @param suffix 后缀
	 * @return 翻译键
	 */
	public String getCommonKey(String suffix) {
		return Util.makeDescriptionId("item", ResourceLocation.fromNamespaceAndPath(modId, "smithing_template." + suffix));
	}
}