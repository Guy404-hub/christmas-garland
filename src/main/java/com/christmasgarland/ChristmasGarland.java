package com.christmasgarland;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class ChristmasGarland implements ModInitializer {
	public static final String MOD_ID = "christmasgarland";

	@Override
	public void onInitialize() {
		ModBlocks.init();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
