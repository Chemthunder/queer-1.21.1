package net.kindling.queer.impl.index;

import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.kindling.queer.impl.Queer;
import net.kindling.queer.impl.client.render.entity.ThrownGlowstickEntityRenderer;
import net.kindling.queer.impl.entity.ThrownGlowstickEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;


public interface QueerEntities {
    EntityType<ThrownGlowstickEntity> GLOWSTICK = create(
            "glowstick",
            EntityType.Builder.create(
                    ThrownGlowstickEntity::new,
                    SpawnGroup.MISC
            ).dimensions(0.4f, 0.4f)
    );


    static <T extends Entity> EntityType<T> create(String name, EntityType.Builder<T> builder) {
        RegistryKey<EntityType<?>> key = RegistryKey.of(RegistryKeys.ENTITY_TYPE, Queer.id(name));
        return Registry.register(Registries.ENTITY_TYPE, key.getValue(), builder.build(String.valueOf(key)));
    }

    static void init() {
        //
    }

    static void clientInit() {
        EntityRendererRegistry.register(GLOWSTICK, ThrownGlowstickEntityRenderer::new);
    }
}
