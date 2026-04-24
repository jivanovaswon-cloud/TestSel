package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    //Додавання драйвера
    protected WebDriver driver;

    //Додавання setup методу
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup(); //Налаштування chromedriver
        driver = new ChromeDriver(); //Створення браузера
        driver.get("https://www.google.com"); //Відкриття сторінки
        driver.manage().window().maximize(); //Додавання maximize
    }
    @AfterMethod
    public void tearDown() { //Додавання tearDown
        if (driver != null) { //Захист
            driver.quit();
        }
    }
}
