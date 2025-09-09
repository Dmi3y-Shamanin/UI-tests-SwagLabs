package UI_Testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.jupiter.api.*;
import java.time.Duration;

// Базовый класс для всех тестов (настройка, подготовка, завершение)
public class BaseTest {
    // Общий экземпляр: управления браузером в тестах.
    protected static WebDriver driver;
    // Общий экземпляр: ожидание, пока элемент появится на странице или выполнится какое-то условие.
    protected static WebDriverWait wait;

    // Page Object'ы для разных страниц.
    protected static LoginPage loginPage;
    protected static InventoryPage inventoryPage;
    protected static CartPage cartPage;
    protected static CheckoutPage checkoutPage;

    // Метод, выполн. один раз перед всеми тестами для инициализации драйвера и Page Object'ов.
    @BeforeAll
    static void setUp() {
        // Класс из Selenium для настройки параметров запуска браузера Chrom:
        // запуск в режиме инкогнито для избежания всплывающих окон с уведомлениями о паролях
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        // options.addArguments("--disable-popup-blocking"); //Отключение всплывающих окон
        // options.addArguments("--disable-notifications"); //Отключение уведомлений

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //Глобальное ожидание перед выбросом исключения
        wait = new WebDriverWait(driver, Duration.ofSeconds(10)); //Создает экземпляр с явным ожиданием
        loginPage = new LoginPage(driver, wait);
        inventoryPage = new InventoryPage(driver, wait);
        cartPage = new CartPage(driver, wait);
        checkoutPage = new CheckoutPage(driver, wait);
    }

    // Метод, выполн. перед каждым отдельным тестом для авторизации.
    @BeforeEach
    void login() {
        // Метод авторизации: переходит на страницу; авторизация; клик по кнопке входа
        loginPage.performLogin("standard_user", "secret_sauce");
        // Ожидание загрузки страницы товаров по url
        try {
            wait.until(ExpectedConditions.urlContains("inventory.html"));
        } catch (Exception e) {
            System.out.println("Страница inventory не загрузилась после логина вовремя.");
        }
    }

    // Метод, выполн. после каждого теста: переход в корзину; очистки корзины; загрузка страницы товара.
    @AfterEach
    void cleanup() {
        try {
            inventoryPage.goToCart();
            cartPage.removeAllItems();
            inventoryPage.goToInventoryPage();
        } catch (Exception e) {
            System.out.println("Предупреждение при очистке: " + e.getMessage());
        }
    }

    // Метод, выполн. один раз после всех тестов: закрытие драйвера.
    @AfterAll
    static void tearDown() {
         if (driver != null) {
            driver.quit();
        }
    }
}