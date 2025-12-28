package dev.rr.bedrock.client.render.hud;

import dev.rr.bedrock.backend.init.ModStackers;
import dev.rr.bedrock.backend.stacked.Stacker;
import dev.rr.bedrock.backend.stacked.StackerHelper;
import dev.rr.bedrock.backend.stacked.StackerInfluence;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;

public class AdvancedF3ScreenRenderer implements HudRenderCallback {
    @Override
    public void onHudRender(DrawContext drawContext, RenderTickCounter renderTickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getDebugHud().shouldShowDebugHud()){
            if (client.player != null){
                int offset = 5;
                for (RegistryEntry<Stacker> stacks : StackerInfluence.getDefault()){
                    drawContext.drawText(
                            client.textRenderer,
                            Text.translatable("stacker."
                            + stacks.value().id().getNamespace() + "." + stacks.value().id().getPath()).append(" | def: " +
                                    StackerHelper.trimTrailingDotZero(
                                            String.valueOf((stacks.equals(ModStackers.ATTACK_COOLDOWN) ?
                                                    StackerHelper.fitsPerSecond(StackerInfluence.getAllValue(client.player, stacks.value().id())) :
                                                    StackerInfluence.getAllValue(client.player, stacks.value().id())))
                                    )),
                            5, offset,
                            0xFFFFFF,
                            true
                    );
                    offset += 10;
                }
            }
        }
    }
}
