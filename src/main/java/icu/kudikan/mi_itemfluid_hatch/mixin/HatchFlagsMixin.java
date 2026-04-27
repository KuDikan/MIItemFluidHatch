package icu.kudikan.mi_itemfluid_hatch.mixin;

import aztech.modern_industrialization.machines.multiblocks.HatchFlags;
import aztech.modern_industrialization.machines.multiblocks.HatchType;
import aztech.modern_industrialization.machines.multiblocks.HatchTypes;
import icu.kudikan.mi_itemfluid_hatch.machines.init.MultiblockBusHatches;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Set;

@Mixin(HatchFlags.class)
public class HatchFlagsMixin {
    @Shadow
    @Final
    private Set<HatchType> allowed;

    @Inject(method = "allows", at = @At("HEAD"), cancellable = true, require = 1)
    public void allows(HatchType type, CallbackInfoReturnable<Boolean> cir) {
        if (type == MultiblockBusHatches.ITEM_FLUID_INPUT) {
            cir.setReturnValue(!allowed.contains(MultiblockBusHatches.ITEM_FLUID_FORBID) && (allowed.contains(HatchTypes.ITEM_INPUT) || allowed.contains(HatchTypes.FLUID_INPUT) || allowed.contains(MultiblockBusHatches.ITEM_FLUID_INPUT)));
        } else if (type == MultiblockBusHatches.ITEM_FLUID_OUTPUT) {
            cir.setReturnValue(!allowed.contains(MultiblockBusHatches.ITEM_FLUID_FORBID) && (allowed.contains(HatchTypes.ITEM_OUTPUT) || allowed.contains(HatchTypes.FLUID_OUTPUT) || allowed.contains(MultiblockBusHatches.ITEM_FLUID_OUTPUT)));
        }
    }
}
