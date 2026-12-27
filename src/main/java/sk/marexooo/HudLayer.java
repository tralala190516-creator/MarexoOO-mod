package sk.marexooo;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudLayerRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.IdentifiedLayer;

/** Registruje HUD tak, aby sa kreslil na obrazovke hry. */
public class HudLayer implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudLayerRegistrationCallback.EVENT.register(layeredDrawer -> layeredDrawer.attachLayerAfter(
                IdentifiedLayer.MISC_OVERLAYS,
                net.minecraft.resources.Identifier.fromNamespaceAndPath("marexooo", "hud"),
                (graphics, deltaTracker) -> Hud.render(
                        graphics,
                        net.minecraft.client.Minecraft.getInstance().font,
                        net.minecraft.client.Minecraft.getInstance().getWindow().getGuiScaledWidth(),
                        net.minecraft.client.Minecraft.getInstance().getWindow().getGuiScaledHeight())));
    }
}
