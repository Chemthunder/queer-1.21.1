package net.kindling.queer.impl.util;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;

import javax.swing.text.html.parser.Entity;

public class ModUtils {

    public static void throwItem(ProjectileEntity entity, float speed, PlayerEntity user) {
        entity.setPosition(user.getX(), user.getEyeY() - 0.10000000149011612, user.getZ());
        entity.setVelocity(user, user.getPitch(), user.getHeadYaw(), 0.0F, 1.5F, 0.0F);
        entity.setPitch(user.getPitch());
        entity.setYaw(user.getHeadYaw());
        entity.setOwner(user);
    }
}
