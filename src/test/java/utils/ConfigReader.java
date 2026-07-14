package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import config.EnvironmentConfig;
import java.io.File;
import java.io.IOException;

public class ConfigReader {
    private static EnvironmentConfig config;

    public static void loadProperties() {
        if (config != null) return;

        // Grab environment parameter from command line execution, defaults to "qa"
        String environment = System.getProperty("env", "qa").toLowerCase();
        String filePath = "src/test/resources/config/env." + environment + ".json";

        try {
            ObjectMapper mapper = new ObjectMapper();
            config = mapper.readValue(new File(filePath), EnvironmentConfig.class);
            System.out.println("Loaded JSON configuration for: " + environment.toUpperCase());
        } catch (IOException e) {
            throw new RuntimeException("Failed to read JSON test data config file: " + filePath, e);
        }
    }

    public static EnvironmentConfig getConfig() {
        if (config == null) {
            loadProperties();
        }
        return config;
    }
}