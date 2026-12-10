package com.rodrigo.automation.mobile;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.WebDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

public class MobileDriverFactory {

    private static final ThreadLocal<AppiumDriver> mobileDriverThreadLocal = new ThreadLocal<>();

    public static void initMobileDriver(String platformName, String deviceName, String appPath) {
        if (mobileDriverThreadLocal.get() == null) {
            try {
                AppiumDriver driver;
                URL serverUrl = URI.create("http://127.0.0.1:4723").toURL();
                if (platformName.equalsIgnoreCase("Android")) {
                    UiAutomator2Options options = new UiAutomator2Options();
                    options.setDeviceName(deviceName);
                    options.setPlatformName("Android");
                    options.setAutomationName("UiAutomator2");
                    options.setAppWaitDuration(Duration.ofSeconds(30));
                    options.setAppWaitActivity("*");
                    if (appPath != null && !appPath.isEmpty()) {
                        options.setApp(appPath);
                    }
                    driver = new AndroidDriver(serverUrl, options);
                } else if (platformName.equalsIgnoreCase("iOS")) {
                    XCUITestOptions options = new XCUITestOptions();
                    options.setDeviceName(deviceName);
                    options.setPlatformName("iOS");
                    options.setAutomationName("XCUITest");
                    options.setWdaLaunchTimeout(Duration.ofSeconds(60));
                    options.setNewCommandTimeout(Duration.ofSeconds(120));
                    if (appPath != null && !appPath.isEmpty()) {
                        options.setApp(appPath);
                    }
                    driver = new IOSDriver(serverUrl, options);
                } else {
                    throw new IllegalArgumentException("Platform not supported: " + platformName);
                }
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                mobileDriverThreadLocal.set(driver);
            } catch (MalformedURLException e) {
                throw new RuntimeException("Wrong URL: " + e.getMessage());
            } catch (Exception e) {
                throw new RuntimeException("Failed: " + e.getMessage());
            }
        }
    }
    public static AppiumDriver getDriver() {
        return mobileDriverThreadLocal.get();
    }

    public static void quitDriver() {
        if (mobileDriverThreadLocal.get() != null) {
            mobileDriverThreadLocal.get().quit();
            mobileDriverThreadLocal.remove();
        }
    }

}
