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
    public static boolean autoSprint = true;
    public static boolean fireHud = true;
    public static boolean shieldHud = true;
    public static boolean totemHud = true;
    public static boolean armorHud = true;
    public static boolean targetHud = true;
    public static boolean performanceMode = false;
    public static String activeTab = "pvp";

    private SpiritConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) return;
        Properties p = new Properties();
        try (Reader reader = Files.newBufferedReader(FILE)) {
            p.load(reader);
            darkTheme = Boolean.parseBoolean(p.getProperty("darkTheme", "true"));
            autoSprint = Boolean.parseBoolean(p.getProperty("autoSprint", "true"));
            fireHud = Boolean.parseBoolean(p.getProperty("fireHud", "true"));
            shieldHud = Boolean.parseBoolean(p.getProperty("shieldHud", "true"));
            totemHud = Boolean.parseBoolean(p.getProperty("totemHud", "true"));
            armorHud = Boolean.parseBoolean(p.getProperty("armorHud", "true"));
            targetHud = Boolean.parseBoolean(p.getProperty("targetHud", "true"));
            performanceMode = Boolean.parseBoolean(p.getProperty("performanceMode", "false"));
            activeTab = p.getProperty("activeTab", "pvp");
        } catch (IOException e) { System.err.println("[SPIRITMod] Could not load config: " + e.getMessage()); }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("darkTheme", Boolean.toString(darkTheme));
        p.setProperty("autoSprint", Boolean.toString(autoSprint));
        p.setProperty("fireHud", Boolean.toString(fireHud));
        p.setProperty("shieldHud", Boolean.toString(shieldHud));
        p.setProperty("totemHud", Boolean.toString(totemHud));
        p.setProperty("armorHud", Boolean.toString(armorHud));
        p.setProperty("targetHud", Boolean.toString(targetHud));
        p.setProperty("performanceMode", Boolean.toString(performanceMode));
        p.setProperty("activeTab", activeTab);
        try { Files.createDirectories(FILE.getParent()); try (Writer writer = Files.newBufferedWriter(FILE)) { p.store(writer, "SPIRITMod settings"); } }
        catch (IOException e) { System.err.println("[SPIRITMod] Could not save config: " + e.getMessage()); }
    }
}
