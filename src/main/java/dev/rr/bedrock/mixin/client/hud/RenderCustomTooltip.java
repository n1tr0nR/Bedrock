package dev.rr.bedrock.mixin.client.hud;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipBackgroundRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TooltipBackgroundRenderer.class)
public abstract class RenderCustomTooltip {
    @Shadow
    private static void renderBorder(DrawContext context, int x, int y, int width, int height, int z, int startColor, int endColor) {
    }

    @Shadow
    private static void renderRectangle(DrawContext context, int x, int y, int width, int height, int z, int color) {
    }
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private static void render(DrawContext context, int x, int y, int width, int height, int z, CallbackInfo ci){
        int finalWidth = width + 3 + 3;
        int finalHeight = height + 3 + 3;
        renderRectangle(context, context.getScaledWindowWidth() - finalWidth, context.getScaledWindowHeight() - finalHeight, finalWidth, finalHeight, z, 0x90000000);
        renderBorder(context, context.getScaledWindowWidth() - finalWidth, context.getScaledWindowHeight() - finalHeight, finalWidth, finalHeight, z, 0xFFa1d5e6, 0xFF76a7cf);

        ci.cancel();
    }
}
