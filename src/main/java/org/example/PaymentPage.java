package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaymentPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public PaymentPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void switchToPaymentFrame() {
        // Ждем до 25 секунд, пока iframe появится (MTS очень медленный)
        WebDriverWait frameWait = new WebDriverWait(driver, java.time.Duration.ofSeconds(25));
        frameWait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("iframe")));
        driver.switchTo().frame(0);
    }

    public String getPaymentSum() {
        // Ищем сумму по классу, который вы нашли на скриншоте (ng-star-inserted)
        // Ищем любой span, в тексте которого есть "BYN"
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[contains(text(), 'BYN')]"))).getText();
    }

    public boolean isCardFieldDisplayed() {
        // Ищем поле для карты по плейсхолдеру
        return !driver.findElements(By.xpath("//input[contains(@placeholder, 'Номер карты')]")).isEmpty();
    }

    public boolean isPaymentIconsDisplayed() {
        // Ищем картинки с логотипами внутри формы
        return !driver.findElements(By.xpath("//img[contains(@src, 'visa') or contains(@src, 'mastercard')]")).isEmpty();
    }
}