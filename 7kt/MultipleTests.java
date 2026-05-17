import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.net.URL;

public class MultipleTests {
    
    static WebDriver driver;
    
    public static void main(String[] args) throws Exception {
        setup();
        
        testGoogleSearch();
        testPageTitle();
        testNavigation();
        
        tearDown();
    }
    
    static void setup() throws Exception {
        ChromeOptions options = new ChromeOptions();
        driver = new RemoteWebDriver(new URL("http://localhost:4444"), options);
        System.out.println("=== Начало тестирования ===\n");
    }
    
    static void testGoogleSearch() {
        try {
            driver.get("https://www.google.com");
            System.out.println(" Тест 1: Google загружен");
        } catch (Exception e) {
            System.out.println(" Тест 1 провален: " + e.getMessage());
        }
    }
    
    static void testPageTitle() {
        String title = driver.getTitle();
        if (title != null && !title.isEmpty()) {
            System.out.println(" Тест 2: Заголовок страницы = " + title);
        } else {
            System.out.println(" Тест 2: Заголовок пустой");
        }
    }
    
    static void testNavigation() {
        try {
            driver.navigate().to("https://www.wikipedia.org");
            System.out.println(" Тест 3: Переход на Wikipedia");
            System.out.println("   Заголовок: " + driver.getTitle());
        } catch (Exception e) {
            System.out.println(" Тест 3 провален");
        }
    }
    
    static void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("\n=== Тестирование завершено ===");
        }
    }
}