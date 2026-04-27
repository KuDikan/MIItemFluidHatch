package icu.kudikan.mi_itemfluid_hatch.mixin;

import aztech.modern_industrialization.client.machines.models.MachineBakedModel;
import aztech.modern_industrialization.client.util.ModelHelper;
import aztech.modern_industrialization.machines.models.MachineModelClientData;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.data.ModelData;
import net.neoforged.neoforge.client.model.pipeline.QuadBakingVertexConsumer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

import static aztech.modern_industrialization.client.machines.models.MachineBakedModel.Z_OFFSET;

@Mixin(MachineBakedModel.class)
public class MachineBakedModelMixin {
    @Inject(method = "getQuads", at = @At("TAIL"))
    public void injectFluidExtractRender(BlockState state, Direction side, RandomSource rand, ModelData extraData, RenderType renderType, CallbackInfoReturnable<List<BakedQuad>> cir,
                                         @Local(name = "data") MachineModelClientData data,
                                         @Local(name = "quads") List<BakedQuad> quads,
                                         @Local(name = "vc") QuadBakingVertexConsumer vc,
                                         @Local(name = "sprites") TextureAtlasSprite[] sprites) {
        if (data != null && data.fluidAutoExtract && data.itemAutoExtract && data.frontDirection != null && data.outputDirection != null && side == data.frontDirection) {
            if (sprites[24] != null) {
                quads.add(ModelHelper.bakeSprite(vc, data.frontDirection, sprites[24], -3.0F * Z_OFFSET));
            }
            if (sprites[26] != null) {
                quads.add(ModelHelper.bakeSprite(vc, data.frontDirection, sprites[26], -3.0F * Z_OFFSET));
            }
        }
    }

    @Redirect(method = "getQuads", at = @At(value = "INVOKE", target = "Ljava/util/List;add(Ljava/lang/Object;)Z", ordinal = 3))
    public <E> boolean redirectFluidExtractAdd(List<E> instance, E e, @Local(argsOnly = true) BlockState state, @Local(name = "data") MachineModelClientData data) {
        if (data.itemAutoExtract && data.outputDirection != null && data.frontDirection != null) {
            return false;
        }
        return instance.add(e);
    }
}
