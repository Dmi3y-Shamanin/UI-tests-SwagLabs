package UI_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

// Page Object для страницы авторизации (https://www.saucedemo.com/).
public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Локаторы для элементов страницы авторизации.
    private By usernameField = By.id("user-name"); // Поле ввода имени пользователя
    private By passwordField = By.id("password"); // Поле ввода пароля
    private By loginButton = By.id("login-button"); // Кнопка входа

    // Конструктор класса LoginPage.
    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Метод ввода имени пользователя: поиск поля по локатору и ввод переданного текста.
    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    // Метод ввода пароля: поиск поля по локатору и ввод переданного текста.
    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    // Метод нажатия на кнопку входа: поиск кнопки по локатору; нажатие кнопки.
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    // Комбинированный метод авторизации: переходит на страницу логина; ввод имя пользователя и пароля; нажатие на кнопку входа.
    public void performLogin(String username, String password) {
        driver.get("https://www.saucedemo.com/");
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
}