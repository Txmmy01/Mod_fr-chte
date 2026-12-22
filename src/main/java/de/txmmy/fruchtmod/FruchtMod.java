package de.txmmy.fruchtmod;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FruchtMod implements ModInitializer {
    public static final String MOD_ID = "fruchtmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.initialize();
        ModBlocks.initialize();
        BerryHarvesting.initialize();
        LOGGER.info("FruchtMod wurde geladen.");
    }
}
