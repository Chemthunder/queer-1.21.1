package net.kindling.queer.impl.client;

import net.fabricmc.api.ClientModInitializer;
import net.kindling.queer.impl.index.QueerBlocks;
import net.kindling.queer.impl.index.QueerEntities;
import net.kindling.queer.impl.index.QueerItems;

public class QueerClient implements ClientModInitializer {
    public void onInitializeClient() {
        QueerEntities.clientInit();
        QueerItems.clientInit();
        QueerBlocks.clientInit();
    }
}
