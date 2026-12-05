package ru.yandex.praktikum.config;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;

public class WebDriverFactory {

    public static WebDriver createDriver() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        WebDriver driver;

        switch (browser) {
            case "yandex":
                File driverFile = new File(AppConfig.YANDEX_DRIVER_PATH);
                if (driverFile.exists()) {
                    System.setProperty("webdriver.chrome.driver", driverFile.getAbsolutePath());
                }
                ChromeOptions yandexOptions = new ChromeOptions();
                String binaryPath = System.getProperty("yandex.binary",
                        System.getenv("LOCALAPPDATA") + "\\Yandex\\YandexBrowser\\Application\\browser.exe");
                if (new File(binaryPath).exists()) {
                    yandexOptions.setBinary(binaryPath);
                }
                yandexOptions.addArguments("--remote-allow-origins=*");
                driver = new ChromeDriver(yandexOptions);
                break;

            case "chrome":
            default:
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--remote-allow-origins=*");
                driver = new ChromeDriver(chromeOptions);
                break;
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        return driver;
    }
}
