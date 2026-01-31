package com.tima.sftests.config;

import java.io.InputStream;
import java.util.Properties;

public class TestConfig {
    private static final Properties properties = new Properties();

    static {
        try (InputStream input = TestConfig.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                System.out.println("config.properties не найден");
            } else {
                properties.load(input);
            }
        } catch (Exception e) {
            System.out.println("Ошибка загрузки config.properties: " + e.getMessage());
        }
    }

    public static String getWebsiteUrl() {
        return properties.getProperty("website.url", "https://www.wikipedia.org");
    }

    public static String getBrowser() {
        return properties.getProperty("browser", "chrome");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(properties.getProperty("headless", "false"));
    }

    public static int getTimeout() {
        return Integer.parseInt(properties.getProperty("timeout", "10"));
    }

    public static String getAppiumServer() {
        return properties.getProperty("appium.server", "http://127.0.0.1:4723");
    }

    public static String getAppPackage() {
        return properties.getProperty("app.package", "org.wikipedia");
    }

    public static String getAppActivity() {
        return properties.getProperty("app.activity", "org.wikipedia.main.MainActivity");
    }

    public static String getDeviceName() {
        return properties.getProperty("device.name", "emulator-5554");
    }
}