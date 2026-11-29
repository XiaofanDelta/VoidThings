package nothing.xiaofan_delta.void_things.datagen.language.type;

import nothing.xiaofan_delta.void_things.datagen.language.LanguageGenerate;

/**
 * 标签页 / JEI 等其他翻译键.
 */
public final class OtherLanguage {
	private OtherLanguage() {
	}

	public static void addLang() {
		LanguageGenerate.addRaw("itemGroup.void_things.void_tab", "Void Things", "无物");
		LanguageGenerate.addRaw("jei.void_things.world_interaction", "World Interaction", "世界交互");
		LanguageGenerate.addRaw(
				"item.void_things.bedrock_shard.desc",
				"Bedrock is supposed to be unbreakable. So why is it in pieces?",
				"基岩本来十分坚硬，但为什么会碎成碎片呢？"
		);
	}
}
