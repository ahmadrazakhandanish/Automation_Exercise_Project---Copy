package com.automationexercise.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.io.File;
import java.io.IOException;

public class BrowserManager {

    public static WebDriver doBrowserSetup() throws IOException {
        WebDriver driver = null;

        // 1. Get browser name from Command Line (-Dbrowser=Edge)
        String name = System.getProperty("browser");

        // 2. Default to Chrome if missing
        if (name == null || name.isEmpty()) {
            name = "Chrome";
        }

        System.out.println("==========================================");
        System.out.println("BROWSER SETUP: REQUESTED BROWSER = " + name);
        System.out.println("==========================================");

        // ============================================================
        // EDGE LOGIC (This fixes your issue)
        // ============================================================
        if (name.equalsIgnoreCase("Edge")) {
            EdgeOptions edgeOptions = new EdgeOptions();

            // Handle Headless Mode
            String headless = System.getProperty("headless", "false");
            if (Boolean.parseBoolean(headless)) {
                edgeOptions.addArguments("--headless=new");
            }

            // Critical Fixes for Edge 142+
            edgeOptions.addArguments("--no-sandbox");
            edgeOptions.addArguments("--disable-dev-shm-usage");
            edgeOptions.addArguments("--remote-allow-origins=*");

            // Driver Path Logic
            String edgeDriverPath = System.getProperty("webdriver.edge.driver");
            if (edgeDriverPath != null && !edgeDriverPath.isEmpty()) {
                File f = new File(edgeDriverPath);
                if (f.exists()) {
                    System.out.println("Using local Edge Driver: " + f.getAbsolutePath());
                    System.setProperty("webdriver.edge.driver", f.getAbsolutePath());
                } else {
                    System.out.println("WARNING: Local driver not found. Trying WebDriverManager...");
                    WebDriverManager.edgedriver().setup();
                }
            } else {
                WebDriverManager.edgedriver().setup();
            }

            driver = new EdgeDriver(edgeOptions);

            // ============================================================
            // CHROME LOGIC
            // ============================================================
        } else if (name.equalsIgnoreCase("Chrome")) {
            ChromeOptions chromeOptions = new ChromeOptions();
            String headless = System.getProperty("headless", "false");
            if (Boolean.parseBoolean(headless)) {
                chromeOptions.addArguments("--headless=new");
            }
            chromeOptions.addArguments("--remote-allow-origins=*");
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver(chromeOptions);

            // ============================================================
            // FIREFOX LOGIC
            // ============================================================
        } else if (name.equalsIgnoreCase("Firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        return driver;
    }
}