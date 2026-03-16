package net.kindling.queer.impl.entity;

import net.kindling.queer.impl.index.QueerItems;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.world.World;

public class ThrownGlowstickEntity extends ThrownItemEntity {
    public ThrownGlowstickEntity(EntityType<? extends ThrownItemEntity> entityType, World world) {
        super(entityType, world);
    }

    protected Item getDefaultItem() {
        return QueerItems.GLOWSTICK;
    }

    protected void onBlockCollision(BlockState state) {
        if (!state.isIn(BlockTags.AIR)) {
            this.discard();
        }
        super.onBlockCollision(state);
    }
}
