package UI_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.StaleElementReferenceException;
import java.time.Duration;
import java.util.List;

// Page Object для главной страницы товаров (https://www.saucedemo.com/inventory.html).
public class InventoryPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Локаторы для элементов страницы товаров.
    private By inventoryItems = By.className("inventory_item"); // Поля карточек товаров
    private By firstAddToCartButton = By.cssSelector(".inventory_item:first-child .btn_inventory"); // Кнопка добавления в корзину первого товара (и удаления)
    private By cartLink = By.className("shopping_cart_link"); // Кнопка корзины
    private By cartBadge = By.className("shopping_cart_badge"); // Значок количества товаров в корзине
    private By sortContainer = By.className("product_sort_container"); // Выпадающий список сортировки
    private By sortOptionLowToHigh = By.cssSelector("option[value='lohi']"); // Опция сортировки по цене
    private By firstItemName = By.cssSelector(".inventory_item:first-child .inventory_item_name"); // Название первого товара
    private By burgerMenuButton = By.id("react-burger-menu-btn"); // Кнопка меню
    private By logoutLink = By.id("logout_sidebar_link"); // Ссылка выхода в меню
    private By itemImages = By.cssSelector(".inventory_item_img img"); // Изображения товаров
    private By itemDescriptions = By.className("inventory_item_desc"); // Описания товаров
    private By itemPrices = By.className("inventory_item_price"); // Цены товаров

    // Конструктор класса InventoryPage.
    public InventoryPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Метод получения количества товаров (карточек) на странице: поиск элементов по локатору; возвращает их количество.
    public int getInventoryItemCount() {
        return driver.findElements(inventoryItems).size();
    }

    // Метод нажатия на кнопку "добавление в корзину" 1-го товара: ожидание кликабельности кнопки по локатору; поиск и клик по кнопке.
    public void clickAddFirstItemToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(firstAddToCartButton));
        driver.findElement(firstAddToCartButton).click();
    }

    // Метод нажатия на кнопку "удаление" 1-го товара из корзины: ожидание кликабельности кнопки по локатору; поиск и клик по кнопке.
    public void clickRemoveFirstItemFromCart() {
        wait.until(ExpectedConditions.elementToBeClickable(firstAddToCartButton));
        driver.findElement(firstAddToCartButton).click();
    }

    // Метод получение текста кнопки добавления/удаления 1-го товара ("Add to cart" или "Remove"):
    //  поиск элемента по локатору; возвращает текст кнопки.
    public String getFirstItemButtonText() {
        return driver.findElement(firstAddToCartButton).getText();
    }

    // Метод получение текста из значка корзины: поиск элемента по локатору; возвращает текст кнопки.
    public String getCartBadgeText() {
        return driver.findElement(cartBadge).getText();
    }

    // Метод получение количества из значка корзины: поиск элемента по локатору; возвращает текст кнопки.
    public int getCartBadgeCount() {
        return driver.findElements(cartBadge).size();
    }

    // Метод нажатия на найденные кнопки "Добавление товаров" до 3 товаров:
    // создаётся список кнопок; Math.min() возвращает минимальное значение (3 или меньше);ожидание кликабельности каждой кнопки;
    // клик по кнопкам; ожидание изменения знака количества товара в корзине (в текстовом формате).
    public void addMultipleItemsToCart() {
        List<WebElement> buttons = driver.findElements(By.cssSelector(".btn_inventory"));
        int itemsToAdd = Math.min(3, buttons.size());
        for (int i = 0; i < itemsToAdd; i++) {
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(buttons.get(i)));
            button.click();
            wait.until(ExpectedConditions.textToBePresentInElement(driver.findElement(cartBadge), String.valueOf(i + 1)));
        }
    }

    // Метод нажатия на кнопку "Корзина": ожидание кликабельности кнопки по локатору; поиск и клик по кнопке; если ошибка, то повтор.
        public void goToCart() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(cartLink));
            driver.findElement(cartLink).click();
        } catch (StaleElementReferenceException e) {
            System.out.println("Элемент cartLink устарел, повторная попытка...");
            wait.until(ExpectedConditions.elementToBeClickable(cartLink));
            driver.findElement(cartLink).click();
        }
    }

    // Метод получения названия первого товара по локатору.
    public String getFirstItemName() {
        return driver.findElement(firstItemName).getText();
    }

    // Метод нажатия на название первого товара, для перехода на страницу деталей первого товара.
    public void goToFirstItemDetails() {
        driver.findElement(firstItemName).click();
    }

    // Метод нажатия на выпадающий список сортировки и сортировку по цене "Price(low to high)".
    public void sortItemsLowToHigh() {
        driver.findElement(sortContainer).click();
        driver.findElement(sortOptionLowToHigh).click();
    }

    // Метод получения количества элементов цен по локатору.
    public int getPriceElementCount() {
        return driver.findElements(itemPrices).size();
    }

    // Метод нажатия на кнопки "Меню" и "Выход из системы" (Logout):
    // ожидание кликабельности каждой кнопки по локатору (максимум 15 секунд); поиск и клик по кнопкам.
    public void logout() {
        wait.withTimeout(Duration.ofSeconds(15)).until(ExpectedConditions.elementToBeClickable(burgerMenuButton));
        driver.findElement(burgerMenuButton).click();
        wait.withTimeout(Duration.ofSeconds(15)).until(ExpectedConditions.elementToBeClickable(logoutLink));
        driver.findElement(logoutLink).click();
     }

    // Метод получения списка элементов изображений товаров по локатору.
    public List<WebElement> getItemImageElements() {
        return driver.findElements(itemImages);
    }

    // Метод получения списка элементов описаний товаров по локатору.
    public List<WebElement> getItemDescriptionElements() {
        return driver.findElements(itemDescriptions);
    }

    // Метод получения списка элементов цен товаров по локатору.
    public List<WebElement> getItemPriceElements() {
        return driver.findElements(itemPrices);
    }

    // Метод загрузки страницы товаров: переход по URL; ожидание загрузки страницы по url; сообщение об ошибке.
    public void goToInventoryPage() {
        driver.get("https://www.saucedemo.com/inventory.html");
        try {
            wait.until(ExpectedConditions.urlContains("inventory.html"));
        } catch (Exception e) {
            System.out.println("Страница inventory не загрузилась вовремя в goToInventoryPage.");
        }
    }
}