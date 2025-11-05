package com.neoseoul.client;

import com.neoseoul.client.render.DokkebiPlayerRenderer;
import com.neoseoul.registry.NSRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class NeoSeoulClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(NSRegistry.DOKKEBI, DokkebiPlayerRenderer::new);
    }
}
