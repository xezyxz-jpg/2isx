package com.pulse.visuals.client.event;

import com.pulse.visuals.XDvisualsClient;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.MinecraftClient;

public class ClientEventHandler {
    private final MinecraftClient client;

    public ClientEventHandler() {
        this.client = MinecraftClient.getInstance();
    }

    public void onClientTick(MinecraftClient client) {
        if (client.world == null || client.player == null) {
            return;
        }

        // Update target HUD every tick
        XDvisualsClient.getTargetHUD().updateTarget(client.player);

        // Update trajectory prediction for projectiles
        XDvisualsClient.getTrajectoryRenderer().update(client.world, client.player);
    }

    public void onWorldRenderEnd(WorldRenderContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null || client.player == null) {
            return;
        }

        // Render all visual effects
        XDvisualsClient.getHitParticleRenderer().render(context);
        XDvisualsClient.getDamageNumberRenderer().render(context);
        XDvisualsClient.getTrajectoryRenderer().render(context);
    }
}
