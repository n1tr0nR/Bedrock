package dev.rr.bedrock.client;

import dev.rr.bedrock.client.render.hud.AdvancedF3ScreenRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class BedrockClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        //Hud Callbacks
        HudRenderCallback.EVENT.register(new AdvancedF3ScreenRenderer());
    }
}
