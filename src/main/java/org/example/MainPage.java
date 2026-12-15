package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Локаторы
    private By phoneInput = By.id("connection-phone");
    private By sumInput = By.id("connection-sum");
    private By emailInput = By.id("connection-email");
    private By continueButton = By.xpath("//button[contains(translate(., 'АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ', 'абвгдеёжзийклмнопрстуфхцчшщъыьэюя'), 'банковская')]");

    // Локаторы для вкладок (Услуги связи, Домашний интернет и т.д.)
    private By tabServices = By.xpath("//span[contains(text(), 'Услуги связи')]");
    private By tabInternet = By.xpath("//span[contains(text(), 'Домашний интернет')]");
    private By tabInstallment = By.xpath("//span[contains(text(), 'Рассрочка')]");
    private By tabDebt = By.xpath("//span[contains(text(), 'Задолженность')]");

    public MainPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Более надежное закрытие куки
    public void closeCookieBanner() {
        try {
            // Ждем появления кнопки и кликаем через JS (чтобы обойти перекрытия)
            WebElement btn = new WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                    .until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[contains(text(), 'Принять')]")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
            Thread.sleep(1000); // Даем баннеру исчезнуть
        } catch (Exception ignored) {}
    }

    // Более универсальный поиск вкладок (ищем по любому тегу, содержащему текст)
    public void clickTab(String tabName) {
        By locator = By.xpath("//*[contains(text(), '" + tabName + "')]");
        WebElement tab = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", tab);
        try { Thread.sleep(1000); } catch (InterruptedException e) {} // Ждем переключения вкладки
    }

    public String getPlaceholderText(String fieldName) {
        By locator = null;
        switch (fieldName) {
            case "phone": locator = phoneInput; break;
            case "sum": locator = sumInput; break;
            case "email": locator = emailInput; break;
        }
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getAttribute("placeholder");
    }

    public void fillForm(String phone, String sum) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput)).sendKeys(phone);
        driver.findElement(sumInput).sendKeys(sum);
    }

    public void clickContinue() {
        WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(continueButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", button);
        wait.until(ExpectedConditions.elementToBeClickable(button)).click();
    }
}