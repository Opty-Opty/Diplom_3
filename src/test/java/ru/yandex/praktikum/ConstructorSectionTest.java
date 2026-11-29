package ru.yandex.praktikum;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import ru.yandex.praktikum.page.MainPage;

import static org.junit.Assert.assertEquals;

public class ConstructorSectionTest extends BaseUiTest {

    @Test
    @DisplayName("Переход к разделу «Соусы» в конструкторе")
    public void switchToSaucesSection() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();

        assertEquals("Соусы", mainPage.getActiveTabText());
    }

    @Test
    @DisplayName("Переход к разделу «Начинки» в конструкторе")
    public void switchToFillingsSection() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingsTab();

        assertEquals("Начинки", mainPage.getActiveTabText());
    }

    @Test
    @DisplayName("Переход к разделу «Булки» в конструкторе")
    public void switchToBunsSection() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingsTab();
        mainPage.clickBunsTab();

        assertEquals("Булки", mainPage.getActiveTabText());
    }
}
