package net.kindling.queer.impl.index;

import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.kindling.queer.impl.Queer;
import net.kindling.queer.impl.block.GlowstickBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;

import java.util.function.Function;

public interface QueerBlocks {
    Block GLOWSTICK = create("glowstick", GlowstickBlock::new, AbstractBlock.Settings.copy(Blocks.CHAIN).sounds(BlockSoundGroup.TRIAL_SPAWNER).emissiveLighting((state, world, pos) -> true).luminance(value -> 9));


    static Block create(String name, Function<AbstractBlock.Settings, Block> factory, AbstractBlock.Settings settings) {
        Block block = factory.apply(settings);
        return Registry.register(Registries.BLOCK, Queer.id(name), block);
    }

    static void init() {}

    static void clientInit() {
        BlockRenderLayerMap.INSTANCE.putBlock(GLOWSTICK, RenderLayer.getCutout());
    }
}
