package ru.spiritmod;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class SpiritScreen extends Screen {
    private String tab = SpiritConfig.activeTab;
    private long openedAt = System.currentTimeMillis();

    public SpiritScreen() { super(Component.literal("SPIRITMod")); }

    @Override
    protected void init() {
        int panelW = Math.min(520, this.width - 36);
        int left = (this.width - panelW) / 2;
        int top = Math.max(24, (this.height - 310) / 2);
        int navY = top + 58;
        addRenderableWidget(Button.builder(Component.literal("Optimization"), b -> setTab("optimization")).bounds(left + 18, navY, 150, 25).build());
        addRenderableWidget(Button.builder(Component.literal("PvP"), b -> setTab("pvp")).bounds(left + 176, navY, 150, 25).build());
        addRenderableWidget(Button.builder(Component.literal("GUI / HUD"), b -> setTab("gui")).bounds(left + 334, navY, 150, 25).build());
        rebuildContent(left, top);
    }

    private void setTab(String next) { tab = next; SpiritConfig.activeTab = next; SpiritConfig.save(); clearWidgets(); init(); }

    private void rebuildContent(int left, int top) {
        int x = left + 24, y = top + 112, w = Math.min(460, this.width - 84);
        if ("optimization".equals(tab)) {
            addToggle(x, y, w, "Performance mode", () -> SpiritConfig.performanceMode, v -> SpiritConfig.performanceMode = v);
            addInfo(x, y + 42, "Performance controls are being expanded for 26.4.");
            addInfo(x, y + 62, "Changes are saved in config/spiritmod.properties.");
        } else if ("gui".equals(tab)) {
            addToggle(x, y, w, "Dark theme", () -> SpiritConfig.darkTheme, v -> SpiritConfig.darkTheme = v);
            addToggle(x, y + 42, w, "Armor HUD", () -> SpiritConfig.armorHud, v -> SpiritConfig.armorHud = v);
            addToggle(x, y + 84, w, "Target HUD (name + skin when available)", () -> SpiritConfig.targetHud, v -> SpiritConfig.targetHud = v);
            addInfo(x, y + 132, "HUD layout and scale controls: coming in the next build.");
        } else {
            addToggle(x, y, w, "Auto sprint (default: Left Ctrl)", () -> SpiritConfig.autoSprint, v -> SpiritConfig.autoSprint = v);
            addToggle(x, y + 42, w, "Fire indicator", () -> SpiritConfig.fireHud, v -> SpiritConfig.fireHud = v);
            addToggle(x, y + 84, w, "Shield indicator", () -> SpiritConfig.shieldHud, v -> SpiritConfig.shieldHud = v);
            addToggle(x, y + 126, w, "Totem indicator", () -> SpiritConfig.totemHud, v -> SpiritConfig.totemHud = v);
            addInfo(x, y + 174, "Auto sprint key can also be changed in Options → Controls.");
        }
        addRenderableWidget(Button.builder(Component.literal("Theme: " + (SpiritConfig.darkTheme ? "Dark" : "Light")), b -> { SpiritConfig.darkTheme = !SpiritConfig.darkTheme; SpiritConfig.save(); setTab(tab); }).bounds(left + 18, top + 266, 150, 25).build());
        addRenderableWidget(Button.builder(Component.literal("Close"), b -> onClose()).bounds(left + Math.min(354, this.width - left - 170), top + 266, 130, 25).build());
    }

    private interface Getter { boolean get(); }
    private interface Setter { void set(boolean value); }
    private void addToggle(int x, int y, int w, String label, Getter getter, Setter setter) {
        addRenderableWidget(Button.builder(Component.literal(label + ": " + (getter.get() ? "ON" : "OFF")), b -> { setter.set(!getter.get()); SpiritConfig.save(); setTab(tab); }).bounds(x, y, w, 28).build());
    }
    private void addInfo(int x, int y, String message) {
        // Rendered as part of the panel below.
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        int panelW = Math.min(520, this.width - 36), panelH = 310;
        int left = (this.width - panelW) / 2, top = Math.max(24, (this.height - panelH) / 2);
        int bg = SpiritConfig.darkTheme ? 0xF0181722 : 0xF0F2F1F8;
        int inner = SpiritConfig.darkTheme ? 0xFF211F30 : 0xFFFFFFFF;
        int accent = SpiritConfig.darkTheme ? 0xFFB69CFF : 0xFF7650C9;
        int fg = SpiritConfig.darkTheme ? 0xFFF5F1FF : 0xFF252235;
        graphics.fill(0, 0, this.width, this.height, 0x88000000);
        graphics.fill(left, top, left + panelW, top + panelH, bg);
        graphics.outline(left, top, panelW, panelH, accent);
        graphics.fill(left + 10, top + 10, left + panelW - 10, top + 46, inner);
        graphics.text(this.font, "SPIRITMod", left + 22, top + 22, accent, true);
        graphics.text(this.font, "Client settings  •  Minecraft 26.4", left + 130, top + 22, fg, false);
        graphics.fill(left + 16, top + 94, left + panelW - 16, top + 248, inner);
        graphics.text(this.font, tab.toUpperCase(), left + 26, top + 100, accent, true);
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        graphics.text(this.font, "SPIRITMod  /  smerk3r", left + 22, top + 286, fg, false);
    }

    @Override public void onClose() { SpiritConfig.save(); super.onClose(); }
}
