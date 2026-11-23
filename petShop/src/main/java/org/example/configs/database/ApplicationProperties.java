package org.example.configs.database;

import io.github.cdimascio.dotenv.Dotenv;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Reads application.properties, allowing process environment variables to override its values. */
public final class ApplicationProperties {
    private static final Properties PROPERTIES = load();
    private static final Dotenv DOTENV = Dotenv.configure().ignoreIfMissing().load();

    private ApplicationProperties() {}

    public static String get(String propertyName, String environmentVariable) {
        String environmentValue = System.getenv(environmentVariable);
        if (environmentValue != null && !environmentValue.isBlank()) {
            return environmentValue;
        }
        String dotenvValue = DOTENV.get(environmentVariable);
        if (dotenvValue != null && !dotenvValue.isBlank()) {
            return dotenvValue;
        }
        String propertyValue = PROPERTIES.getProperty(propertyName);
        if (propertyValue == null || propertyValue.isBlank()) {
            throw new IllegalStateException("Configuração ausente: " + propertyName + " / " + environmentVariable);
        }
        return propertyValue;
    }

    public static String jdbcUrl() {
        return "jdbc:postgresql://%s:%s/%s".formatted(
                get("db.host", "DB_HOST"),
                get("db.port", "DB_PORT"),
                get("db.name", "DB_NAME"));
    }

    public static String databaseUser() {
        return get("db.user", "DB_USER");
    }

    public static String databasePassword() {
        return get("db.password", "DB_PASSWORD");
    }

    private static Properties load() {
        Properties properties = new Properties();
        try (InputStream input = ApplicationProperties.class.getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (input == null) {
                throw new IllegalStateException("application.properties não foi encontrado no classpath");
            }
            properties.load(input);
            return properties;
        } catch (IOException exception) {
            throw new IllegalStateException("Não foi possível carregar application.properties", exception);
        }
    }
}
