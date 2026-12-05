package ru.yandex.praktikum;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import ru.yandex.praktikum.config.AppConfig;
import ru.yandex.praktikum.model.User;
import ru.yandex.praktikum.page.LoginPage;
import ru.yandex.praktikum.page.RegisterPage;
import ru.yandex.praktikum.util.UserGenerator;

import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseUiTest {

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    public void successfulRegistrationRedirectsToLogin() {
        driver.get(AppConfig.REGISTER_URL);
        User user = UserGenerator.getRandomUser();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register(user.getName(), user.getEmail(), user.getPassword());

        LoginPage loginPage = new LoginPage(driver);
        assertTrue("После успешной регистрации должна открыться страница входа",
                loginPage.isLoginHeaderDisplayed());

        accessToken = userApiClient.loginUserAndGetToken(user);
    }

    @Test
    @DisplayName("Ошибка при регистрации с паролем короче 6 символов")
    public void registrationWithShortPasswordShowsError() {
        driver.get(AppConfig.REGISTER_URL);
        User user = UserGenerator.getRandomUser();
        user.setPassword("12345");

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register(user.getName(), user.getEmail(), user.getPassword());

        assertTrue("Должно отображаться сообщение «Некорректный пароль»",
                registerPage.isPasswordErrorDisplayed());
    }
}
