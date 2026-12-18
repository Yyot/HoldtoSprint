package holdtosprint;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import net.fabricmc.loader.api.FabricLoader;

final class Config {
    static boolean enabled = true;
    static double delay = 3.0;
    static boolean resetOnWall = false;
    static boolean resetOnStop = false;
    static boolean swim = true;
    static boolean keepRunning = false;

    private Config() {
    }

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("holdtosprint.properties");
    }

    static void load() {
        if (!Files.exists(file())) {
            return;
        }

        Properties properties = new Properties();
        try (BufferedReader reader = Files.newBufferedReader(file())) {
            properties.load(reader);
        } catch (Exception e) {
            System.err.println("[Hold to Sprint] Could not read settings: " + e);
            return;
        }

        enabled = readBoolean(properties, "enabled", enabled);
        delay = readDelay(properties, delay);
        resetOnWall = readBoolean(properties, "resetOnWall", resetOnWall);
        resetOnStop = readBoolean(properties, "resetOnStop", resetOnStop);
        swim = readBoolean(properties, "swim", swim);
        keepRunning = readBoolean(properties, "keepRunning", keepRunning);
    }

    private static boolean readBoolean(Properties properties, String key, boolean fallback) {
        String value = properties.getProperty(key);
        if (value == null) {
            return fallback;
        }
        if ("true".equalsIgnoreCase(value.trim())) {
            return true;
        }
        if ("false".equalsIgnoreCase(value.trim())) {
            return false;
        }
        return fallback;
    }

    private static double readDelay(Properties properties, double fallback) {
        String value = properties.getProperty("delay");
        if (value == null) {
            return fallback;
        }
        try {
            double parsed = Double.parseDouble(value.trim());
            return Double.isFinite(parsed) && parsed >= 0.0 && parsed <= 10.0 ? parsed : fallback;
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    static void save() {
        Properties properties = new Properties();
        properties.setProperty("enabled", String.valueOf(enabled));
        properties.setProperty("delay", String.valueOf(delay));
        properties.setProperty("resetOnWall", String.valueOf(resetOnWall));
        properties.setProperty("resetOnStop", String.valueOf(resetOnStop));
        properties.setProperty("swim", String.valueOf(swim));
        properties.setProperty("keepRunning", String.valueOf(keepRunning));

        try {
            Files.createDirectories(file().getParent());
            try (BufferedWriter writer = Files.newBufferedWriter(file())) {
                properties.store(writer, "Hold to Sprint");
            }
        } catch (Exception e) {
            System.err.println("[Hold to Sprint] Could not save settings: " + e);
        }
    }
}
