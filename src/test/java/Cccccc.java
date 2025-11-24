import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

public class Cccccc {

    @Test
    public void testLoginUsingCookies() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--password-store=basic"); // отключает smart password manager

        // Отключаем встроенные уведомления безопасности
        options.setExperimentalOption("prefs", java.util.Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.default_content_setting_values.notifications", 2, // блокировать уведомления
                "safebrowsing.enabled", false // отключает предупреждения безопасности (опционально)
        ));

        // Скрываем инфобар "Автоматизация"
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        // 1. Открываем страницу логина
        driver.get("https://the-internet.herokuapp.com/login");

        // 2. Выполняем вход
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.className("radius")).click();


        Thread.sleep(3000);
        // 3. Сохраняем cookie
        Set<Cookie> savedCookies = driver.manage().getCookies();

        // 4. Удаляем все cookie — "выходим из системы"
        driver.manage().deleteAllCookies();
        driver.get("https://the-internet.herokuapp.com/login"); // возвращаемся на логин

        // 5. Восстанавливаем cookie
        driver.get("https://the-internet.herokuapp.com"); // открываем домен
        for (Cookie cookie : savedCookies) {
            driver.manage().addCookie(cookie);
        }

        Thread.sleep(3000);
        // 6. Переходим в защищённую зону
        driver.get("https://the-internet.herokuapp.com/secure");



        // 7. Проверяем, что мы залогинены
        String pageSource = driver.getPageSource();
        Assert.assertTrue(
                pageSource.contains("Welcome to the Secure Area"),
                "Пользователь не авторизован через cookie!"
        );
    }
}
