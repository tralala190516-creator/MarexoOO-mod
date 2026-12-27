package sk.marexooo;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/** HUD sa kresli z vlastneho tikania, bez Fabric vrstiev. */
public final class HudRender implements ClientModInitializer {
    private static boolean hooked;

    @Override
    public void onInitializeClient() {
        hooked = true;
    }

    public static boolean hooked() { return hooked; }

    /** Volane z MarexoooMod kazdy tik, kreslenie prebieha v Screen lekcii. */
    public static void draw(GuiGraphicsExtractor g) {
        Minecraft mc = Minecraft.getInstance();
        Hud.render(g, mc.font, mc.getWindow().getGuiScaledWidth(), mc.getWindow().getGuiScaledHeight());
    }
}
