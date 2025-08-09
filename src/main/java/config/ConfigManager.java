package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {

    private static Properties properties;

    // Static block to load the config only once
    static {
        try (FileInputStream fis = new FileInputStream("src/main/resources/config/config.properties")) {
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to load config.properties file.", e);
        }
    }

    // Public method to get property by key
    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("❌ Property not found in config file: " + key);
        }
        return value.trim();
    }

    // Overloaded method to provide default fallback
    public static String get(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue).trim();
    }
}
