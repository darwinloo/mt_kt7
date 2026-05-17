import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.URL;

public class GridTest {
    public static void main(String[] args) throws Exception {
        System.out.println("Запуск теста через Selenium Grid...");
        
        // Используем DesiredCapabilities вместо ChromeOptions
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setBrowserName("chrome");
        
        // Подключаемся к хабу
        WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444"), caps);
        
        try {
            driver.get("https://www.google.com");
            System.out.println("✓ Google открыт");
            System.out.println("  Заголовок: " + driver.getTitle());
            
            Thread.sleep(2000);
            System.out.println("\n Тест успешно выполнен!");
            
        } catch (Exception e) {
            System.out.println(" Ошибка: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("Браузер закрыт");
        }
    }
}