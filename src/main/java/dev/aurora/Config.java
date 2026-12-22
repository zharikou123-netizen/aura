package dev.aurora;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class Config {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("aurora.properties");

    public static void load() {
        if (!Files.exists(FILE)) return;
        Properties p = new Properties();
        try (Reader r = Files.newBufferedReader(FILE)) {
            p.load(r);
        } catch (IOException e) {
            return;
        }
        for (Module m : Module.values()) {
            m.enabled = Boolean.parseBoolean(p.getProperty(m.name(), String.valueOf(m.enabled)));
        }
    }

    public static void save() {
        Properties p = new Properties();
        for (Module m : Module.values()) p.setProperty(m.name(), String.valueOf(m.enabled));
        try (Writer w = Files.newBufferedWriter(FILE)) {
            p.store(w, "Aurora Client");
        } catch (IOException e) {
            System.err.println("Aurora: cannot save config: " + e.getMessage());
        }
    }
}
