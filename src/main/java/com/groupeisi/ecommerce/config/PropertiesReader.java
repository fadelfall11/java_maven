package com.groupeisi.ecommerce.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Lecture de fichiers properties (optionnel).
 */
public final class PropertiesReader {

    private PropertiesReader() {
    }

    public static Properties load(String resourceName) throws IOException {
        Properties props = new Properties();
        try (InputStream is = PropertiesReader.class.getClassLoader().getResourceAsStream(resourceName)) {
            if (is != null) {
                props.load(is);
            }
        }
        return props;
    }

    public static String get(String resourceName, String key) {
        try {
            Properties p = load(resourceName);
            return p.getProperty(key);
        } catch (IOException e) {
            return null;
        }
    }
}
