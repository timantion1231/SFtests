package com.tima.sftests.mobile.drivers;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import com.tima.sftests.config.TestConfig;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;

public class AppiumDriverSetup {

    public static AndroidDriver createDriver() {
        try {
            System.out.println("Создание Appium драйвера");

            if (!isAppiumServerRunning()) {
                String errorMsg = "Appium сервер не запущен. Запустите Appium сервер на " + TestConfig.getAppiumServer();
                System.out.println(errorMsg);
                throw new RuntimeException(errorMsg);
            }

            UiAutomator2Options options = new UiAutomator2Options();
            options.setUdid(TestConfig.getDeviceName());
            options.setPlatformName("Android");
            options.setAutomationName("UiAutomator2");
            options.setAppPackage(TestConfig.getAppPackage());
            options.setAppActivity(TestConfig.getAppActivity());
            options.setNoReset(false);
            options.setAutoGrantPermissions(true);
            options.setNewCommandTimeout(Duration.ofSeconds(30));

            URL url = new URL(TestConfig.getAppiumServer());
            AndroidDriver driver = new AndroidDriver(url, options);

            System.out.println("Appium драйвер создан успешно");
            return driver;

        } catch (Exception e) {
            System.out.println("Ошибка создания драйвера: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private static boolean isAppiumServerRunning() {
        try {
            URL url = new URL(TestConfig.getAppiumServer() + "/status");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(3000);
            connection.setReadTimeout(3000);
            int responseCode = connection.getResponseCode();
            return responseCode == 200;
        } catch (Exception e) {
            return false;
        }
    }
}