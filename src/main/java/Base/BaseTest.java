package Base;

import Pages.ElementPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {
    public static WebDriver driver;
    ElementPage elementPage;
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

    }
    public void closeBrowser() {
        driver.quit();
    }

}
