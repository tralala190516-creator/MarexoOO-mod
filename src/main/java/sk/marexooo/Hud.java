package sk.marexooo;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;

/** HUD: IP, suradnice, FPS, castice a chunky na obrazovke. */
public final class Hud {
    private Hud() { }

    public static void render(GuiGraphicsExtractor g, Font font, int width, int height) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return;

        int x = 6;
        int y = 6;
        int gap = 12;

        if (Settings.showIp) {
            label(g, font, x, y, "IP: " + serverIp(mc));
            y += gap;
        }
        if (Settings.showCoords) {
            label(g, font, x, y, "XYZ: " + (int) player.getX() + " " + (int) player.getY() + " " + (int) player.getZ());
            y += gap;
        }
        if (Settings.showFps) {
            label(g, font, x, y, "FPS: " + Minecraft.getInstance().getFps());
            y += gap;
        }
        if (Settings.showParticles) {
            label(g, font, x, y, "Particles: on   " + particleCount(mc));
            y += gap;
        }
        if (Settings.showChunks) {
            label(g, font, x, y, "Chunks: " + chunkInfo(mc));
            y += gap;
        }
    }

    private static void label(GuiGraphicsExtractor g, Font font, int x, int y, String text) {
        g.fill(x - 2, y - 2, x + font.width(text) + 3, y + 9, 0x99000000);
        g.text(font, text, x, y, Christmas.WHITE);
    }

    private static String serverIp(Minecraft mc) {
        try {
            var server = mc.getCurrentServer();
            if (server != null && server.ip != null && !server.ip.isEmpty()) return server.ip;
        } catch (Exception e) {
            // v singleplayeri nie je ziadna adresa
        }
        return "singleplayer";
    }

    private static String chunkInfo(Minecraft mc) {
        ClientLevel level = mc.level;
        if (level == null) return "-";
        int render = 8;
        try {
            render = mc.options.renderDistance().get();
        } catch (Exception e) {
            // keby sa nastavenie nedalo precitat, ostane 8
        }
        return render + " (loaded " + countChunks(mc) + ")";
    }

    private static int countChunks(Minecraft mc) {
        try {
            return mc.level.getChunkSource().getLoadedChunksCount();
        } catch (Exception e) {
            return 0;
        }
    }

    private static String particleCount(Minecraft mc) {
        try {
            return "(" + mc.particleEngine.countParticles() + ")";
        } catch (Exception e) {
            return "";
        }
    }
}
