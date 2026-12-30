package fastimageframes.mixin;

//#if MC >= 26.2
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import fastimageframes.bake.BakedFrames;
import fastimageframes.render.Occlusion;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelExtractor.class)
public class LevelExtractorMixin {

    @Inject(method = "extract", at = @At("HEAD"))
    private void fif$beginFrame(CallbackInfo ci) {
        BakedFrames.beginGpuFrame();
        Occlusion.beginFrame();
        BakedFrames.INSTANCE.bakePending();
    }

    @ModifyExpressionValue(method = "extractVisibleEntities", require = 0,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;entitiesForRendering()Ljava/lang/Iterable;"))
    private Iterable<Entity> fif$skipBakedFrames(Iterable<Entity> entities, @Local(argsOnly = true) Frustum frustum) {
        return BakedFrames.visibleEntities(entities, frustum);
    }
}
//#endif
