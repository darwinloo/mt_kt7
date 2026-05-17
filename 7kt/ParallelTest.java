import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.net.URL;

public class ParallelTest {
    public static void main(String[] args) throws Exception {
        
        // Тест в Chrome
        Thread chromeTest = new Thread(() -> {
            try {
                ChromeOptions options = new ChromeOptions();
                WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444"), options);
                driver.get("https://www.google.com");
                System.out.println(" Chrome: " + driver.getTitle());
                driver.quit();
            } catch (Exception e) {
                System.out.println(" Chrome ошибка: " + e.getMessage());
            }
        });
        
        // Тест в Firefox (если есть узел с Firefox)
        Thread firefoxTest = new Thread(() -> {
            try {
                FirefoxOptions options = new FirefoxOptions();
                WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444"), options);
                driver.get("https://www.yandex.ru");
                System.out.println(" Firefox: " + driver.getTitle());
                driver.quit();
            } catch (Exception e) {
                System.out.println(" Firefox ошибка: " + e.getMessage());
            }
        });
        
        chromeTest.start();
        firefoxTest.start();
        
        chromeTest.join();
        firefoxTest.join();
        
        System.out.println("\n Все параллельные тесты завершены!");
    }
}