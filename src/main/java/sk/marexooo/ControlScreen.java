package sk.marexooo;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Vianocne menu: CONTROL / ON-OFF pre HUD prvky. */
public class ControlScreen extends Screen {
    private static final String[] LABELS = {
            "Show IP", "Show Coords", "Show FPS", "Show Particles", "Show Chunks", "FreeLook"
    };

    public ControlScreen() { super(Component.literal("Marexooo Control")); }

    @Override
    public boolean isPauseScreen() { return false; }

    @Override
    protected void init() {
        int cx = width / 2;
        for (int i = 0; i < LABELS.length; i++) {
            final String label = LABELS[i];
            String text = onOff(label);
            int x = cx - 156 + (i % 2) * 160;
            int y = 46 + (i / 2) * 26;
            addRenderableWidget(Button.builder(Component.literal(text), b -> toggle(label))
                    .bounds(x, y, 152, 20).build());
        }
        addRenderableWidget(Button.builder(Component.literal("Close"), b -> onClose())
                .bounds(cx - 156, height - 34, 152, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Reset"), b -> reset())
                .bounds(cx + 4, height - 34, 152, 20).build());
    }

    private String onOff(String label) {
        boolean on = switch (label) {
            case "Show IP" -> Settings.showIp;
            case "Show Coords" -> Settings.showCoords;
            case "Show FPS" -> Settings.showFps;
            case "Show Particles" -> Settings.showParticles;
            case "Show Chunks" -> Settings.showChunks;
            default -> Settings.freeLook;
        };
        String value = on ? "ON" : "OFF";
        return label + ": " + value;
    }

    private void toggle(String label) {
        switch (label) {
            case "Show IP" -> Settings.showIp = !Settings.showIp;
            case "Show Coords" -> Settings.showCoords = !Settings.showCoords;
            case "Show FPS" -> Settings.showFps = !Settings.showFps;
            case "Show Particles" -> Settings.showParticles = !Settings.showParticles;
            case "Show Chunks" -> Settings.showChunks = !Settings.showChunks;
            default -> Settings.freeLook = !Settings.freeLook;
        }
        Store.save();
        rebuildWidgets();
    }

    private void reset() {
        Settings.showIp = false;
        Settings.showCoords = false;
        Settings.showFps = true;
        Settings.showParticles = true;
        Settings.showChunks = false;
        Settings.freeLook = false;
        Store.save();
        rebuildWidgets();
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        super.extractRenderState(g, mouseX, mouseY, delta);
        int cx = width / 2;
        // vianocny ram
        g.fill(0, 0, width, 32, 0xCC8E1B1B);
        g.fill(0, height - 46, width, height, 0xCC2E7D32);
        g.centeredText(font, "* MAREXOOO CONTROL *", cx, 12, Christmas.GOLD);
        g.centeredText(font, "Merry Christmas - click to turn things ON or OFF", cx, height - 58, Christmas.SNOW);
        Christmas.snow(g, font, width, height);
    }
}
