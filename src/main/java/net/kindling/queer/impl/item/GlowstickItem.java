package net.kindling.queer.impl.item;

import net.kindling.queer.impl.client.render.entity.ThrownGlowstickEntityRenderer;
import net.kindling.queer.impl.entity.ThrownGlowstickEntity;
import net.kindling.queer.impl.index.QueerBlocks;
import net.kindling.queer.impl.index.QueerEntities;
import net.kindling.queer.impl.util.ModUtils;
import net.minecraft.block.Block;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class GlowstickItem extends BlockItem {
    public GlowstickItem(Settings settings) {
        super(QueerBlocks.GLOWSTICK, settings);
    }

    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);

        if (world instanceof ServerWorld serverWorld) {
            ThrownGlowstickEntity entity = new ThrownGlowstickEntity(QueerEntities.GLOWSTICK, serverWorld);
            ModUtils.throwItem(entity, 1.5f, user);
            user.swingHand(hand);
            serverWorld.spawnEntity(entity);

            if (!user.isCreative()) {
                stack.decrement(1);
            }
        }
        return super.use(world, user, hand);
    }


}
