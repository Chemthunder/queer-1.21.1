package net.kindling.queer.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.dimension.DimensionTypes;
import org.spongepowered.asm.mixin.Mixin;

import java.util.OptionalLong;

@Mixin(DimensionType.class)
public abstract class DimensionTypeMixin {

    @WrapMethod(method = "hasFixedTime")
    private boolean queer$silly(Operation<OptionalLong> original) {
        return false;
    }

    @WrapMethod(method = "natural")
    private boolean queer$w(Operation<OptionalLong> original) {
        return true;
    }

    @WrapMethod(method = "bedWorks")
    private boolean queer$b(Operation<OptionalLong> original) {
        return true;
    }

    @WrapMethod(method = "fixedTime")
    private OptionalLong queer$c(Operation<OptionalLong> original) {
        DimensionType dimensionType = (DimensionType) (Object) this;

        if (dimensionType != null) {
            if (dimensionType.equals(DimensionTypes.OVERWORLD)) {
                return original.call();
            }
        }
        return OptionalLong.of(18000);
    }
}