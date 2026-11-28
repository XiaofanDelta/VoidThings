package nothing.xiaofan_delta.void_things.datagen.language.type;

import nothing.xiaofan_delta.void_things.datagen.language.LanguageGenerate;

public final class FluidLanguage {
	private FluidLanguage() {
	}

	public static void addLang() {
		LanguageGenerate.addFluidWithBucket("water", "§1§m§oWater§r", "§1§m§o水§r");
		LanguageGenerate.addBlock("water", "§1§m§oWater§r", "§1§m§o水§r");
	}
}
