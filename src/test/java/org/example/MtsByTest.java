package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class MtsByTest {
    private WebDriver driver;
    private WebDriverWait wait;
    private MainPage mainPage;
    private PaymentPage paymentPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://www.mts.by");

        mainPage = new MainPage(driver, wait);
        paymentPage = new PaymentPage(driver, wait);

        mainPage.closeCookieBanner();
    }

    @Test
    public void testPlaceholders() {
        System.out.println("Проверка плейсхолдеров...");
        mainPage.clickTab("Услуги связи");
        try { Thread.sleep(2000); } catch (InterruptedException e) {}

        assertEquals("Номер телефона", mainPage.getPlaceholderText("phone"));
        assertEquals("Сумма", mainPage.getPlaceholderText("sum"));
        assertEquals("E-mail для отправки чека", mainPage.getPlaceholderText("email"));
    }

    @Test
    public void testPaymentFlow() {
        System.out.println("Заполнение формы и проверка окна оплаты...");

        mainPage.fillForm("297777777", "10");
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        mainPage.clickContinue();

        // Переключаемся в окно оплаты (iframe)
        paymentPage.switchToPaymentFrame();

        // Проверяем сумму
        String sum = paymentPage.getPaymentSum();
        assertTrue(sum.contains("10"), "Сумма в окне оплаты не совпадает: " + sum);

        assertTrue(paymentPage.isCardFieldDisplayed(), "Поле ввода карты не найдено");
        assertTrue(paymentPage.isPaymentIconsDisplayed(), "Иконки платежных систем не найдены");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}