package net.sdam.templatemod;

import net.fabricmc.api.ModInitializer;

import net.sdam.templatemod.block.ModBlocks;
import net.sdam.templatemod.item.ModItemGroups;
import net.sdam.templatemod.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TemplateMod implements ModInitializer {
	public static final String MOD_ID = "template-mod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();

		ModBlocks.registerModBlocks();
		ModItems.registerModItems();
	}
}