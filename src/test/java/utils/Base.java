package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Base {

    public static Properties property;

    static {
        try {
            property = new Properties();

            String path = "src/test/resources/apiConfig.properties";
            File file = new File(path);

            if (file.exists()) {
                try (FileInputStream fis = new FileInputStream(file)) {
                    property.load(fis);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Unable to load API configuration", e);
        }
    }

    public static String getGorestToken() {
        String token = System.getenv("GOREST_TOKEN");

        if (token == null || token.isBlank()) {
            throw new IllegalStateException(
                    "GOREST_TOKEN environment variable is not configured"
            );
        }

        return token;
    }
}