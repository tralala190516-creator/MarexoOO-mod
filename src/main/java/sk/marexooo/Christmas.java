package sk.marexooo;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;

/** Vianocne farby, snehove vlocky a text HUD. */
public final class Christmas {
    public static final int RED = 0xFFC62828;
    public static final int DARK_RED = 0xFF8E1B1B;
    public static final int GREEN = 0xFF2E7D32;
    public static final int GOLD = 0xFFFFD700;
    public static final int WHITE = 0xFFFFFFFF;
    public static final int SNOW = 0xFFEAF6FF;

    private Christmas() { }

    /** Farba textu podla nazvu polozky. */
    public static int colorOf(String label) {
        return switch (label) {
            case "Show IP" -> RED;
            case "Show Coords" -> GREEN;
            case "Show FPS" -> GOLD;
            case "Show Particles" -> SNOW;
            case "Show Chunks" -> 0xFF3B7A57;
            case "FreeLook" -> DARK_RED;
            default -> WHITE;
        };
    }

    /** Padajuce vlocky: kresli sa na konci, aby boli nad vsetkym. */
    public static void snow(GuiGraphicsExtractor g, Font font, int width, int height) {
        long t = System.currentTimeMillis() / 40;
        for (int i = 0; i < 60; i++) {
            long x = (i * 7919L + t * (1 + i % 3)) % Math.max(1, width);
            long y = (i * 104729L + t * (2 + i % 4)) % Math.max(1, height);
            g.fill((int) x, (int) y, (int) x + 2, (int) y + 2, SNOW);
        }
    }
}
