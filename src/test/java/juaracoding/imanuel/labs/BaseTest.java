package juaracoding.imanuel.labs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import juaracoding.imanuel.labs.listeners.ScreenshotListener;
import juaracoding.imanuel.labs.pages.LoginPage;

@Listeners(ScreenshotListener.class)
public abstract class BaseTest {
    protected WebDriver driver;
    protected String baseUrl = "https://www.saucedemo.com/";

    @BeforeMethod
    public void setUp(ITestContext context) {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        context.setAttribute("driver", driver);
        driver.get(baseUrl);
    }

    @AfterMethod
    public void teardown(ITestContext context) {
        if (driver != null) {
        driver.quit();
        }
    }

    public void preTestLogin(String username, String password) {
    LoginPage loginPage = new LoginPage(driver);
    loginPage.login(username, password);
  }
}
