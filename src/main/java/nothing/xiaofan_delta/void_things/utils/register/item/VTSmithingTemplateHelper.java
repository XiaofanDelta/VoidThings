package nothing.xiaofan_delta.void_things.utils.register.item;

import nothing.xiaofan_delta.void_things.VoidThings;
import nothing.xiaofan_delta.void_things.api.register.item.AbstractSmithingTemplateHelper;

/**
 * 绑定 Void Things 命名空间的锻造模板工具.
 * <p>
 * 通用逻辑见 {@link AbstractSmithingTemplateHelper}, 本类只负责传入 mod id.
 */
public final class VTSmithingTemplateHelper extends AbstractSmithingTemplateHelper {
	public static final VTSmithingTemplateHelper INSTANCE = new VTSmithingTemplateHelper();

	private VTSmithingTemplateHelper() {
		super(VoidThings.MODID);
	}
}