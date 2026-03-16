package net.kindling.queer.impl.index;

import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.kindling.queer.impl.Queer;
import net.kindling.queer.impl.client.render.item.GlowstickItemRenderer;
import net.kindling.queer.impl.item.GlowstickItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.LinkedHashMap;
import java.util.Map;

public interface QueerItems {
    Map<Item, Identifier> ITEMS = new LinkedHashMap<>();

    Item GLOWSTICK = create("glowstick", new GlowstickItem(new Item.Settings().maxCount(16)));

    static <T extends Item> T create(String name, T item) {
        ITEMS.put(item, Queer.id(name));
        return item;
    }

    static void init() {
        ITEMS.forEach((item, id) -> Registry.register(Registries.ITEM, id, item));
    }

    static void clientInit() {
        BuiltinItemRendererRegistry.INSTANCE.register(GLOWSTICK, new GlowstickItemRenderer());
    }
}
//   BuiltinItemRendererRegistry.INSTANCE.register(GLOWSTICK, (stack, mode, matrices, vertexConsumers, light, overlay) -> {
//
//            VertexConsumer vc = vertexConsumers.getBuffer(RenderLayer.getEntityCutout(EMISSIVE_TEXTURE));
//
//            model.render(
//                    matrices,
//                    vc,
//                    LightmapTextureManager.MAX_LIGHT_COORDINATE,
//                    overlay
//            );
//        });