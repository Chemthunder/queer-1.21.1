package net.kindling.queer.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.block.BedBlock;
import net.minecraft.world.World;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.dimension.DimensionTypes;
import org.spongepowered.asm.mixin.Mixin;

import java.awt.*;

@Mixin(BedBlock.class)
public abstract class BedBlockMixin {
    @WrapMethod(method = "isBedWorking")
    private static boolean queer$forceBedWorkInAllDimensions(World world, Operation<Boolean> original) {
        return true;
    }
}
