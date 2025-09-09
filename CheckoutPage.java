package UI_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.StaleElementReferenceException;

// Page Object для страницы оформления заказа (https://www.saucedemo.com/checkout-step-one.html).
    public class CheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Локаторы для элементов страницы оформления заказа.
    private By continueButton = By.id("continue"); // Кнопка продолжения
    private By cancelButton = By.id("cancel"); // Кнопка отмены
    private By firstNameField = By.id("first-name"); // Поле имени
    private By lastNameField = By.id("last-name"); // Поле фамилии
    private By postalCodeField = By.id("postal-code"); // Поле индекса

    // Конструктор класса CheckoutPage.
    public CheckoutPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Метод нажатия на кнопку "Продолжить": ожидание кликабельности кнопки по локатору; поиск и клик по кнопке; если ошибка, то повтор.
    public void clickContinue() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(continueButton));
            driver.findElement(continueButton).click();
        } catch (StaleElementReferenceException e) {
            System.out.println("Элемент continue устарел, повторная попытка...");
            wait.until(ExpectedConditions.elementToBeClickable(continueButton));
            driver.findElement(continueButton).click();
        }
    }

    // Метод нажатия на кнопку "Отмена": ожидание кликабельности кнопки по локатору; поиск и клик по кнопке.
    public void clickCancel() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelButton));
        driver.findElement(cancelButton).click();
    }

    // Метод проверки отображения сообщение об ошибке: проверяет наличие строки "Error" в полном HTML-коде страницы.
    public boolean isErrorDisplayed() {
        return driver.getPageSource().contains("Error");
    }

    // Метод для получения текущего URL страницы: возвращает строку с текущим URL.
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}