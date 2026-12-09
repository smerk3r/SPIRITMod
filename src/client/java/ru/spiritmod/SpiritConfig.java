package ru.spiritmod;

import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class SpiritConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("spiritmod.properties");
    public static boolean darkTheme = true;
    public static boolean armorHud = true;
    public static boolean chatAnimations = true;
    public static boolean performanceMode = false;
    public static String activeTab = "gui";

    private SpiritConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) return;
        Properties p = new Properties();
        try (Reader reader = Files.newBufferedReader(FILE)) {
            p.load(reader);
            darkTheme = Boolean.parseBoolean(p.getProperty("darkTheme", "true"));
            armorHud = Boolean.parseBoolean(p.getProperty("armorHud", "true"));
            chatAnimations = Boolean.parseBoolean(p.getProperty("chatAnimations", "true"));
            performanceMode = Boolean.parseBoolean(p.getProperty("performanceMode", "false"));
            activeTab = p.getProperty("activeTab", "gui");
        } catch (IOException e) { System.err.println("[SPIRITMod] Could not load config: " + e.getMessage()); }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("darkTheme", Boolean.toString(darkTheme));
        p.setProperty("armorHud", Boolean.toString(armorHud));
        p.setProperty("chatAnimations", Boolean.toString(chatAnimations));
        p.setProperty("performanceMode", Boolean.toString(performanceMode));
        p.setProperty("activeTab", activeTab);
        try {
            Files.createDirectories(FILE.getParent());
            try (Writer writer = Files.newBufferedWriter(FILE)) { p.store(writer, "SPIRITMod settings"); }
        } catch (IOException e) { System.err.println("[SPIRITMod] Could not save config: " + e.getMessage()); }
    }
}
