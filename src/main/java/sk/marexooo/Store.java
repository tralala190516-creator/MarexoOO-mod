package sk.marexooo;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import net.minecraft.client.Minecraft;

/** Ulozenie nastaveni na disk. */
public final class Store {
    private Store() { }

    private static Path file() {
        return Minecraft.getInstance().gameDirectory.toPath().resolve("marexooo.properties");
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("showIp", String.valueOf(Settings.showIp));
        p.setProperty("showCoords", String.valueOf(Settings.showCoords));
        p.setProperty("showFps", String.valueOf(Settings.showFps));
        p.setProperty("showParticles", String.valueOf(Settings.showParticles));
        p.setProperty("showChunks", String.valueOf(Settings.showChunks));
        p.setProperty("freeLook", String.valueOf(Settings.freeLook));
        try {
            Files.createDirectories(file().getParent());
            try (OutputStream out = Files.newOutputStream(file())) {
                p.store(out, "Marexooo Mod");
            }
        } catch (Exception e) {
            // ked sa nepodari ulozit, mod funguje dalej
        }
    }

    public static void load() {
        if (!Files.isRegularFile(file())) return;
        Properties p = new Properties();
        try (InputStream in = Files.newInputStream(file())) {
            p.load(in);
        } catch (Exception e) {
            return;
        }
        Settings.showIp = yes(p, "showIp", Settings.showIp);
        Settings.showCoords = yes(p, "showCoords", Settings.showCoords);
        Settings.showFps = yes(p, "showFps", Settings.showFps);
        Settings.showParticles = yes(p, "showParticles", Settings.showParticles);
        Settings.showChunks = yes(p, "showChunks", Settings.showChunks);
        Settings.freeLook = yes(p, "freeLook", Settings.freeLook);
    }

    private static boolean yes(Properties p, String key, boolean fallback) {
        String value = p.getProperty(key);
        return value == null ? fallback : Boolean.parseBoolean(value);
    }
}
