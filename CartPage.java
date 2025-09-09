package UI_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.StaleElementReferenceException;
import java.util.List;

// Page Object для страницы "Корзина" (https://www.saucedemo.com/cart.html).
public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Локаторы для элементов страницы корзины.
    private By cartItemRemoveButtons = By.cssSelector(".cart_item .btn_secondary"); // Список всех кнопок удаления товаров из корзины
    private By checkoutButton = By.id("checkout"); // Кнопка оформления заказа
    private By continueShoppingButton = By.id("continue-shopping"); // Кнопка продолжить покупки
    private By cartTitle = By.cssSelector(".title"); // Заголовок страницы:"Your Cart"

    // Конструктор класса CartPage.
    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Метод нажатия на кнопки очистки Корзины: создаёт список кнопок удаления товара по локатору; поиск и клик по кнопкам.
    public void removeAllItems() {
        List<WebElement> removeButtons = driver.findElements(cartItemRemoveButtons);
        removeButtons.forEach(button -> button.click());
    }

    // Метод нажатия на кнопку "Оформление заказа": ожидание кликабельности кнопки по локатору; поиск и клик по кнопке.
    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
        driver.findElement(checkoutButton).click();
    }

    // Метод нажатия на кнопку "Продолжить покупки":
    // ожидание кликабельности кнопки по локатору; поиск и клик по кнопке; если ошибка, то повтор.
    public void clickContinueShopping() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton));
            driver.findElement(continueShoppingButton).click();
        } catch (StaleElementReferenceException e) {
            System.out.println("Элемент continue-shopping устарел, повторная попытка...");
            wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton));
            driver.findElement(continueShoppingButton).click();
        }
    }

    // Метод проверки загрузки страницы "Корзина": проверяет наличие подстроки "Your Cart" в полном HTML-коде страницы.
    public boolean isCartPageLoaded() {
        return driver.getPageSource().contains("Your Cart");
    }

    // Метод проверки нахождения товар в корзине:
    // принимает название товара; проверяет наличие названия товара в полном HTML-коде страницы.
    public boolean isItemInCart(String itemName) {
        return driver.getPageSource().contains(itemName);
    }

    // Метод для получения текущего URL страницы: возвращает строку с текущим URL.
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}