package dev.rr.bedrock.mixin.client.hud;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.DebugHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(value = DebugHud.class)
public abstract class DisableDebugHud {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void disableDebug(DrawContext context, CallbackInfo ci){
        ci.cancel();
    }
}
