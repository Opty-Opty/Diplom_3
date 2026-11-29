package ru.yandex.praktikum.page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final WebDriver driver;

    private final By loginAccountButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath(".//p[text()='Личный Кабинет']");
    private final By createOrderButton = By.xpath(".//button[text()='Оформить заказ']");

    private final By bunsTab = By.xpath(".//span[text()='Булки']/parent::div");
    private final By saucesTab = By.xpath(".//span[text()='Соусы']/parent::div");
    private final By fillingsTab = By.xpath(".//span[text()='Начинки']/parent::div");

    private final By activeTab = By.xpath(".//div[contains(@class, 'tab_tab_type_current')]/span");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Нажать кнопку «Войти в аккаунт» на главной странице")
    public void clickLoginAccountButton() {
        driver.findElement(loginAccountButton).click();
    }

    @Step("Нажать кнопку «Личный кабинет» в шапке")
    public void clickPersonalAccountButton() {
        driver.findElement(personalAccountButton).click();
    }

    @Step("Проверить отображение кнопки «Оформить заказ»")
    public boolean isCreateOrderButtonDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(createOrderButton));
        return driver.findElement(createOrderButton).isDisplayed();
    }

    @Step("Переключиться на раздел «Булки»")
    public void clickBunsTab() {
        driver.findElement(bunsTab).click();
    }

    @Step("Переключиться на раздел «Соусы»")
    public void clickSaucesTab() {
        driver.findElement(saucesTab).click();
    }

    @Step("Переключиться на раздел «Начинки»")
    public void clickFillingsTab() {
        driver.findElement(fillingsTab).click();
    }

    @Step("Получить название активного раздела конструктора")
    public String getActiveTabText() {
        return driver.findElement(activeTab).getText();
    }
}
