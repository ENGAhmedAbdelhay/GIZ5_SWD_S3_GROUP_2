import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class StepDefinitions {

    WebDriver driver;

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("the user is on the Checkout Overview page with Backpack and Bike Light")
    public void userIsOnCheckoutOverview() {
        driver.get("https://www.saucedemo.com");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("first-name")).sendKeys("Hager");
        driver.findElement(By.id("last-name")).sendKeys("Ahmed");
        driver.findElement(By.id("postal-code")).sendKeys("12345");
        driver.findElement(By.id("continue")).click();
    }

    @Then("the item total should be {string}")
    public void itemTotalShouldBe(String expected) {
        Assert.assertTrue(driver.findElement(By.className("summary_subtotal_label")).getText().contains(expected));
    }

    @Then("the tax should be {string}")
    public void taxShouldBe(String expected) {
        Assert.assertTrue(driver.findElement(By.className("summary_tax_label")).getText().contains(expected));
    }

    @Then("the grand total should be {string}")
    public void grandTotalShouldBe(String expected) {
        Assert.assertTrue(driver.findElement(By.className("summary_total_label")).getText().contains(expected));
    }

    @Then("the payment info should show {string}")
    public void paymentInfoShouldShow(String expected) {
        Assert.assertTrue(driver.findElement(By.className("summary_info")).getText().contains(expected));
    }

    @Then("the shipping info should show {string}")
    public void shippingInfoShouldShow(String expected) {
        Assert.assertTrue(driver.findElement(By.className("summary_info")).getText().contains(expected));
    }

    @When("the user clicks the Finish button")
    public void userClicksFinish() {
        driver.findElement(By.id("finish")).click();
    }

    @Then("the user should be redirected to the order confirmation page")
    public void redirectedToConfirmation() {
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-complete"));
    }

    @When("the user clicks the Cancel button")
    public void userClicksCancel() {
        driver.findElement(By.id("cancel")).click();
    }

    @Then("the user should be redirected to the Products page")
    public void redirectedToProducts() {
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Then("the page title should be {string}")
    public void pageTitleShouldBe(String expected) {
        Assert.assertEquals(driver.findElement(By.className("title")).getText(), expected);
    }

    @When("the user refreshes the page")
    public void userRefreshesPage() {
        driver.navigate().refresh();
    }
}