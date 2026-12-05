package hooks;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Hooks {
    private static WebDriver driver;

    @Before
    public void setup(){
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }
    public static WebDriver getDriver(){
        return driver;
    }
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
