package icu.kudikan.mi_itemfluid_hatch.machines.init;

import aztech.modern_industrialization.MI;
import aztech.modern_industrialization.api.energy.CableTier;
import aztech.modern_industrialization.datagen.model.MachineModelProperties;
import aztech.modern_industrialization.datagen.model.MachineModelsToGenerate;
import aztech.modern_industrialization.inventory.ConfigurableFluidStack;
import aztech.modern_industrialization.inventory.ConfigurableItemStack;
import aztech.modern_industrialization.inventory.MIInventory;
import aztech.modern_industrialization.inventory.SlotPositions;
import aztech.modern_industrialization.machines.MachineBlockEntity;
import aztech.modern_industrialization.machines.gui.MachineGuiParameters;
import aztech.modern_industrialization.machines.init.MachineRegistrationHelper;
import aztech.modern_industrialization.machines.models.MachineCasing;
import aztech.modern_industrialization.machines.models.MachineCasings;
import aztech.modern_industrialization.machines.multiblocks.HatchType;
import aztech.modern_industrialization.machines.multiblocks.HatchTypes;
import icu.kudikan.mi_itemfluid_hatch.machines.blockentities.hatches.ItemFluidHatch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MultiblockBusHatches {
    public static final HatchType ITEM_FLUID_INPUT = HatchTypes.register(MI.id("item_fluid_input"), MI.id("item_fluid_input_hatch"));
    public static final HatchType ITEM_FLUID_OUTPUT = HatchTypes.register(MI.id("item_fluid_output"), MI.id("item_fluid_output_hatch"));
    public static final HatchType ITEM_FLUID_FORBID = HatchTypes.register(MI.id("forbid_item_fluid"), MI.id("forbid_item_fluid_hatch"));
    private static final int HATCH_SLOT_X = 70;
    private static final int HATCH_SLOT_Y = 40;

    public static void init() {
        registerItemFluidHatches("Bronze", "bronze", MachineCasings.BRONZE, 4, 1, 1);
        registerItemFluidHatches("Steel", "steel", MachineCasings.STEEL, 16, 1, 2);
        registerItemFluidHatches("Advanced", "advanced", CableTier.MV.casing, 64, 2, 2);
        registerItemFluidHatches("Turbo", "turbo", CableTier.HV.casing, 256, 3, 3);
        registerItemFluidHatches("Highly Advanced", "highly_advanced", CableTier.EV.casing, 1024, 3, 5);
    }

    public static void registerItemFluidHatches(String englishPrefix, String prefix, MachineCasing casing, int bucketCapacity, int columSlotsCount, int rowSlotsCount) {
        if (rowSlotsCount < 1 || columSlotsCount < 1) {
            rowSlotsCount = columSlotsCount = 1;
        }
        int totalSlotsCount = rowSlotsCount * columSlotsCount;
        int finalRowSlotsCount = rowSlotsCount;
        int finalColumSlotsCount = columSlotsCount;

        for (int iter = 0; iter < 2; ++iter) {
            boolean input = iter == 0;
            String machine = prefix + "_item_fluid_" + (input ? "input" : "output") + "_hatch";
            String englishName = englishPrefix + " Item&Fluid" + (input ? " Input" : " Output") + " Hatch";
            MachineRegistrationHelper.registerMachine(englishName, machine, bet -> {
                List<ConfigurableItemStack> itemStacks = new ArrayList<>();
                for (int i = 0; i < totalSlotsCount; ++i) {
                    if (input) {
                        itemStacks.add(ConfigurableItemStack.standardInputSlot());
                    } else {
                        itemStacks.add(ConfigurableItemStack.standardOutputSlot());
                    }
                }
                List<ConfigurableFluidStack> fluidStacks = Collections
                        .singletonList(input ? ConfigurableFluidStack.standardInputSlot(bucketCapacity * 1000L)
                                : ConfigurableFluidStack.standardOutputSlot(bucketCapacity * 1000L));

                MIInventory inventory = new MIInventory(itemStacks, fluidStacks, new SlotPositions.Builder().addSlots(HATCH_SLOT_X - 9 * finalRowSlotsCount + 9, HATCH_SLOT_Y - 9 * finalColumSlotsCount + 7, finalRowSlotsCount, finalColumSlotsCount).build(),
                        new SlotPositions.Builder().addSlot(HATCH_SLOT_X + 9 * finalRowSlotsCount + 27, HATCH_SLOT_Y - 2).build());
                return new ItemFluidHatch(bet, new MachineGuiParameters.Builder(machine, true).build(), input, !prefix.startsWith("bronze"), inventory);
            }, MachineBlockEntity::registerFluidApi, MachineBlockEntity::registerItemApi);


            var model = new MachineModelProperties.Builder(casing);
            model.addOverlay("side", MI.id("block/machines/hatch_misc/overlay_side"));
            model.addOverlay("output", MI.id("block/overlays/output_misc"));
            model.addOverlay("fluid_auto", MI.id("block/overlays/fluid_auto"));
            model.addOverlay("item_auto", MI.id("block/overlays/item_auto"));
            MachineModelsToGenerate.register(machine, model.build());
        }
    }
}
