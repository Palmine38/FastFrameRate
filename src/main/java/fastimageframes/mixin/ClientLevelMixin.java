package fastimageframes.mixin;

import fastimageframes.render.Occlusion;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public class ClientLevelMixin {

    @Inject(method = "sendBlockUpdated", at = @At("HEAD"))
    private void fif$blockUpdated(BlockPos pos, BlockState before, BlockState after, int flags, CallbackInfo ci) {
        Occlusion.blockChanged(pos, before, after);
    }

    @Inject(method = "setBlocksDirty", at = @At("HEAD"))
    private void fif$blockReplaced(BlockPos pos, BlockState before, BlockState after, CallbackInfo ci) {
        Occlusion.blockChanged(pos, before, after);
    }
}
