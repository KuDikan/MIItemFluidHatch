package icu.kudikan.mi_itemfluid_hatch.mixin;

import aztech.modern_industrialization.compat.kubejs.machine.RegisterHatchesEventJS;
import aztech.modern_industrialization.machines.models.MachineCasings;
import icu.kudikan.mi_itemfluid_hatch.machines.init.MultiblockBusHatches;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(RegisterHatchesEventJS.class)
public class RegisterHatchesEventJSMixin {
    @Unique
    public void itemFluid(String englishPrefix, String prefix, String casing, int bucketCapacity, int rows, int columns) {
        MultiblockBusHatches.registerItemFluidHatches(englishPrefix, prefix, MachineCasings.get(casing), bucketCapacity, rows, columns);
    }
}
