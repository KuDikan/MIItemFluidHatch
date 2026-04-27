package icu.kudikan.mi_itemfluid_hatch.machines.blockentities.hatches;

import aztech.modern_industrialization.MIText;
import aztech.modern_industrialization.MITooltips;
import aztech.modern_industrialization.inventory.ConfigurableFluidStack;
import aztech.modern_industrialization.inventory.ConfigurableItemStack;
import aztech.modern_industrialization.inventory.MIInventory;
import aztech.modern_industrialization.machines.BEP;
import aztech.modern_industrialization.machines.components.OrientationComponent;
import aztech.modern_industrialization.machines.gui.MachineGuiParameters;
import aztech.modern_industrialization.machines.guicomponents.AutoExtract;
import aztech.modern_industrialization.machines.multiblocks.HatchBlockEntity;
import aztech.modern_industrialization.machines.multiblocks.HatchType;
import aztech.modern_industrialization.util.FluidHelper;
import icu.kudikan.mi_itemfluid_hatch.machines.init.MultiblockBusHatches;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ItemFluidHatch extends HatchBlockEntity {
    private final boolean input;
    private final boolean upgradesToSteel;
    private final MIInventory inventory;

    public ItemFluidHatch(BEP bep, MachineGuiParameters guiParams, boolean input, boolean upgradesToSteel, MIInventory inventory) {
        super(bep, guiParams, new OrientationComponent.Params(true, true, true, true));
        this.input = input;
        this.upgradesToSteel = upgradesToSteel;
        this.inventory = inventory;
        this.registerComponents(inventory);
        this.registerGuiComponent(new AutoExtract(this.orientation, input));
    }

    @Override
    public @NotNull HatchType getHatchType() {
        return this.input ? MultiblockBusHatches.ITEM_FLUID_INPUT : MultiblockBusHatches.ITEM_FLUID_OUTPUT;
    }

    @Override
    public boolean upgradesToSteel() {
        return this.upgradesToSteel;
    }

    @Override
    public @NotNull MIInventory getInventory() {
        return this.inventory;
    }


    public void appendFluidInputs(List<ConfigurableFluidStack> list) {
        if (this.input) {
            list.addAll(this.inventory.getFluidStacks());
        }

    }

    public void appendFluidOutputs(List<ConfigurableFluidStack> list) {
        if (!this.input) {
            list.addAll(this.inventory.getFluidStacks());
        }

    }

    protected void tickTransfer() {
        if (this.orientation.extractItems) {
            if (this.input) {
                this.inventory.autoInsertItems(this.level, this.worldPosition, this.orientation.outputDirection);
            } else {
                this.inventory.autoExtractItems(this.level, this.worldPosition, this.orientation.outputDirection);
            }
        }
        if (this.orientation.extractFluids) {
            if (this.input) {
                this.inventory.autoInsertFluids(this.level, this.worldPosition, this.orientation.facingDirection);
            } else {
                this.inventory.autoExtractFluids(this.level, this.worldPosition, this.orientation.facingDirection);
            }
        }
    }


    public @NotNull List<Component> getTooltips() {
        return List.of(MITooltips.line(MIText.HatchCapacityItem).arg(this.inventory.getItemStacks().size()).build(),
                MITooltips.line(MIText.HatchCapacityFluid).arg(FluidHelper.getFluidAmountLarge(this.inventory.getFluidStacks().getFirst().getCapacity()), (t) -> t.setStyle(MITooltips.NUMBER_TEXT)).build());
    }

    public void appendItemInputs(List<ConfigurableItemStack> list) {
        if (this.input) {
            list.addAll(this.inventory.getItemStacks());
        }

    }

    public void appendItemOutputs(List<ConfigurableItemStack> list) {
        if (!this.input) {
            list.addAll(this.inventory.getItemStacks());
        }

    }
}
