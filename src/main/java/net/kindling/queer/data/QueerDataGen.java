package net.kindling.queer.data;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.kindling.queer.data.provider.QueerLangGen;
import net.kindling.queer.data.provider.QueerModelGen;

public class QueerDataGen implements DataGeneratorEntrypoint {
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(QueerModelGen::new);
        pack.addProvider(QueerLangGen::new);
	}
}
