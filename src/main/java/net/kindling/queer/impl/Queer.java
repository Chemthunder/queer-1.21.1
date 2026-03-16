package net.kindling.queer.impl;

import net.fabricmc.api.ModInitializer;

import net.kindling.queer.impl.index.QueerBlocks;
import net.kindling.queer.impl.index.QueerEntities;
import net.kindling.queer.impl.index.QueerItems;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Queer implements ModInitializer {
	public static final String MOD_ID = "queer";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public void onInitialize() {
        QueerItems.init();
        QueerBlocks.init();
        QueerEntities.init();


		LOGGER.info("wren gfys");
	}

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}