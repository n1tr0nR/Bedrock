package dev.rr.bedrock.mixin.client.hud;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.OrderedTextTooltipComponent;
import net.minecraft.client.gui.tooltip.TooltipBackgroundRenderer;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.client.gui.tooltip.TooltipPositioner;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Vector2ic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Objects;

@Mixin(DrawContext.class)
public abstract class MoveTooltipText {
    @Shadow
    public abstract int getScaledWindowWidth();

    @Shadow
    public abstract int getScaledWindowHeight();

    @Shadow
    @Final
    private MatrixStack matrices;
    @Shadow
    @Final
    private VertexConsumerProvider.Immediate vertexConsumers;

    @Shadow
    @Deprecated
    public abstract void draw(Runnable drawCallback);

    @Inject(method = "drawTooltip(Lnet/minecraft/client/font/TextRenderer;Ljava/util/List;IILnet/minecraft/client/gui/tooltip/TooltipPositioner;)V", at = @At("HEAD"), cancellable = true)
    private void moveText(TextRenderer textRenderer, List<TooltipComponent> components, int x, int y, TooltipPositioner positioner, CallbackInfo ci){
        if (!components.isEmpty()) {
            int i = 0;
            int j = components.size() == 1 ? -2 : 0;

            for(TooltipComponent tooltipComponent : components) {
                int k = tooltipComponent.getWidth(textRenderer);
                if (k > i) {
                    i = k;
                }

                j += tooltipComponent.getHeight();
            }

            int margin = 3;
            int n = this.getScaledWindowWidth() - i - margin;
            int o = this.getScaledWindowHeight() - j - margin - 1;
            this.matrices.push();
            int p = 400;
            int finalI = i;
            int finalJ = j;
            this.draw(() -> TooltipBackgroundRenderer.render((DrawContext) (Object) this, n, o, finalI, finalJ, 400));
            this.matrices.translate(0.0F, 0.0F, 400.0F);
            int q = o;

            for(int r = 0; r < components.size(); ++r) {
                TooltipComponent tooltipComponent2 = (TooltipComponent)components.get(r);
                tooltipComponent2.drawText(textRenderer, n, q, this.matrices.peek().getPositionMatrix(), this.vertexConsumers);
                q += tooltipComponent2.getHeight() + (r == 0 ? 2 : 0);
            }

            q = o;

            for(int r = 0; r < components.size(); ++r) {
                TooltipComponent tooltipComponent2 = (TooltipComponent)components.get(r);
                tooltipComponent2.drawItems(textRenderer, n, q, (DrawContext) (Object) this);
                q += tooltipComponent2.getHeight() + (r == 0 ? 2 : 0);
            }

            this.matrices.pop();
        }
        ci.cancel();
    }
}
