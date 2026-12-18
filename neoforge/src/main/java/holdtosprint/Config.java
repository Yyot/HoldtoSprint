package holdtosprint;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import net.neoforged.fml.loading.FMLPaths;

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
        return FMLPaths.CONFIGDIR.get().resolve("holdtosprint.properties");
    }

    static void load() {
        if (!Files.exists(file())) {
            return;
        }
        Properties properties = new Properties();
        try (BufferedReader reader = Files.newBufferedReader(file())) {
            properties.load(reader);
            enabled = Boolean.parseBoolean(properties.getProperty("enabled", "true"));
            double d = Double.parseDouble(properties.getProperty("delay", "3.0"));
            delay = d >= 0.0 && d <= 10.0 ? d : 3.0;
            resetOnWall = Boolean.parseBoolean(properties.getProperty("resetOnWall", "false"));
            resetOnStop = Boolean.parseBoolean(properties.getProperty("resetOnStop", "false"));
            swim = Boolean.parseBoolean(properties.getProperty("swim", "true"));
            keepRunning = Boolean.parseBoolean(properties.getProperty("keepRunning", "false"));
        } catch (Exception e) {
            System.err.println("[Hold to Sprint] Could not read settings: " + e);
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
