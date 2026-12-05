package ru.yandex.praktikum;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import ru.yandex.praktikum.api.UserApiClient;
import ru.yandex.praktikum.config.AppConfig;
import ru.yandex.praktikum.config.WebDriverFactory;

public class BaseUiTest {

    protected WebDriver driver;
    protected UserApiClient userApiClient;
    protected String accessToken;

    @Before
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        userApiClient = new UserApiClient();
        driver.get(AppConfig.BASE_URL);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        if (accessToken != null) {
            userApiClient.deleteUser(accessToken);
        }
    }
}
