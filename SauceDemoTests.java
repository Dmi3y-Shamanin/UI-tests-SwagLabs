package UI_Testing;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


public class SauceDemoTests extends BaseTest {

    // Тест 1: Проверка загрузки страницы товаров: присутствие товаров на странице (количество > 0); наличие заголовка "Swag Labs".
    @Test
    public void test01_InventoryPageLoads() {
        assertTrue(inventoryPage.getInventoryItemCount() > 0, "На странице нет товаров");
        assertTrue(driver.getTitle().contains("Swag Labs"), "Заголовок страницы не содержит 'Swag Labs'");
    }

    // Тест 2: Проверка добавления 1-го товара в корзину: клик по кнопке; смена текста кнопки с "Add to cart" на "Remove";
    // отображение "1" в значке корзины.
    @Test
    public void test02_AddItemToCart() {
        inventoryPage.clickAddFirstItemToCart();
        assertEquals("Remove", inventoryPage.getFirstItemButtonText(), "После добавления товара текст кнопки не сменился на 'Remove'");
        assertEquals("1", inventoryPage.getCartBadgeText(), "В значке корзины не отображается 1 после добавления товара");
    }

    // Тест 3: Проверка удаления 1-го товара из корзины: 2 клика по кнопке; смена текста кнопки с "Remove" на "Add to cart";
    //  исчезновение значка корзины (количество = 0).
    @Test
    public void test03_RemoveItemFromCart() {
        inventoryPage.clickAddFirstItemToCart();
        inventoryPage.clickRemoveFirstItemFromCart();
        assertEquals("Add to cart", inventoryPage.getFirstItemButtonText(), "После удаления товара текст кнопки не сменился на 'Add to cart'");
        assertEquals(0, inventoryPage.getCartBadgeCount(), "После удаления товара Корзина не пуста");
    }

    // Тест 4: Проверка добавление нескольких товаров в корзину: добавление до 3 товаров; отображение в значке товаров их количества.
    @Test
    public void test04_AddMultipleItems() {
        inventoryPage.addMultipleItemsToCart();
        assertEquals("3", inventoryPage.getCartBadgeText(), "Количество товаров в корзине неверное");
    }

    // Тест 5: Проверка перехода на страницу корзины: клик по кнопке; соответствие заголовка страницы "Your Cart".
    @Test
    public void test05_NavigateToCart() {
        inventoryPage.goToCart();
        assertTrue(cartPage.isCartPageLoaded(), "Страница не содержит заголовок 'Your Cart'");
    }

    // Тест 6: Проверка наличия товара в корзине: получение названия 1-го товара; добавление товара в корзину;
    // переход в корзину; присутствие названия товара на странице корзины.
    @Test
    public void test06_ItemsInCart() {
        String itemName = inventoryPage.getFirstItemName();
        inventoryPage.clickAddFirstItemToCart();
        inventoryPage.goToCart();
        assertTrue(cartPage.isItemInCart(itemName), "Товар не найден в корзине");
    }

    // Тест 7: Проверка отображения цен товаров после сортировки товаров по возрастанию цены: сортировка; наличие цен на странице > 0.
    @Test
    public void test07_ProductSorting() {
        inventoryPage.sortItemsLowToHigh();
        assertTrue(inventoryPage.getPriceElementCount() > 0, "Цены товаров не найдены");
    }

    // Тест 8: Проверка перехода на страницу деталей товара: получение названия 1-го товара; переход на страницу;
    // наличие в URL страницы "inventory-item"; присутствие названия товара на странице
    @Test
    public void test08_ProductDetails() {
        String itemName = inventoryPage.getFirstItemName();
        inventoryPage.goToFirstItemDetails();
        assertTrue(driver.getCurrentUrl().contains("inventory-item"), "Неверный URL страницы товара");
        assertTrue(driver.getPageSource().contains(itemName), "Название товара не найдено на странице");
    }

    // Тест 9: Проверка оформления заказа с пустыми полями: переход в корзину; нажатие кнопок оформления заказа и продолжить;
    // отображение сообщения об ошибке.
    @Test
    public void test09_CheckoutWithEmptyFields() {
        inventoryPage.goToCart();
        cartPage.clickCheckout();
        checkoutPage.clickContinue();
        assertTrue(checkoutPage.isErrorDisplayed(), "Сообщение об ошибке не отображается");
    }

    // Тест 10: Проверка выхода из системы: нажатие кнопки Logout; нахождение на странице авторизации.
    @Test
    public void test10_Logout() {
        inventoryPage.logout();
        assertEquals("https://www.saucedemo.com/", driver.getCurrentUrl(), "Неверный URL после выхода из системы");
    }

    // Тест 11: Проверка наличия изображений у товаров: получение списка элементов изображений; список не пуст;
    // проход по каждому элементу в списке; наличие у каждого изображения атрибута src (пути к файлу изображения).
    @Test
    public void test11_ProductImages() {
        List<WebElement> images = inventoryPage.getItemImageElements();
        assertFalse(images.isEmpty(), "Изображения товаров не найдены");
        for (WebElement img : images) {
            assertFalse(img.getAttribute("src").isEmpty(), "Изображение не имеет источника");
        }
    }

    // Тест 12: Проверка наличия описаний у товаров: получение списка элементов описаний; список не пуст;
    // проход по каждому элементу в списке; получение текстового содержимого; оно не является пустой строкой.
    @Test
    public void test12_ProductDescriptions() {
        List<WebElement> descriptions = inventoryPage.getItemDescriptionElements();
        assertFalse(descriptions.isEmpty(), "Описания товаров не найдены");
        for (WebElement desc : descriptions) {
        assertFalse(desc.getText().isEmpty(), "Описание товара пустое");
        }
    }

    // Тест 13: Проверка наличия и формата цен у товаров: получение списка элементов цен; список не пуст;
    // проход по каждому элементу в списке; получение текстового содержимого; текст (цена) начинается с символа доллара "$
    @Test
    public void test13_ProductPrices() {
        List<WebElement> prices = inventoryPage.getItemPriceElements();
        assertFalse(prices.isEmpty(), "Цены товаров не найдены");
        for (WebElement price : prices) {
            assertTrue(price.getText().startsWith("$"), "Цена не начинается с символа $");
        }
    }

    // Тест 14: Проверка кнопки возврата на страницу товара "Continue Shopping": добавление товара в корзину;
    // переход в корзину; нажатие кнопки "Continue Shopping"; нахождение на странице товаров.
    @Test
    public void test14_ContinueShopping() {
        inventoryPage.clickAddFirstItemToCart();
        inventoryPage.goToCart();
        cartPage.clickContinueShopping();
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl(), "Неверный URL после нажатия Continue Shopping");
    }

    // Тест 15: Проверка отмены оформления заказа: переход в корзину; нажатие кнопки оформления заказа "Checkout";
    //  нажатие кнопки отмена "Cancel"; ожидание смены URL на страницу корзины; нахождение на странице корзины.
    @Test
    public void test15_CancelCheckout() {
        inventoryPage.goToCart();
        cartPage.clickCheckout();
        checkoutPage.clickCancel();
        WebDriverWait localWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        localWait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/cart.html"));
        assertEquals("https://www.saucedemo.com/cart.html", cartPage.getCurrentUrl(), "Неверный URL после отмены оформления заказа");
    }
}