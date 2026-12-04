import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CheckoutOverviewTest {

    WebDriver driver;

    @BeforeMethod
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
        driver.get("https://www.saucedemo.com");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        // add Backpack + Bike Light, then go to Checkout Overview
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("first-name")).sendKeys("Hager");
        driver.findElement(By.id("last-name")).sendKeys("Ahmed");
        driver.findElement(By.id("postal-code")).sendKeys("12345");
        driver.findElement(By.id("continue")).click();
    }

    private double money(String text) {
        return Double.parseDouble(text.substring(text.indexOf("$") + 1).trim());
    }

    // TC_OVER_001: item total, tax, grand total
    @Test
    public void TC_OVER_001_verifyTotals() {
        Assert.assertTrue(driver.findElement(By.className("summary_subtotal_label")).getText().contains("$39.98"));
        Assert.assertTrue(driver.findElement(By.className("summary_tax_label")).getText().contains("$3.20"));
        Assert.assertTrue(driver.findElement(By.className("summary_total_label")).getText().contains("$43.18"));
    }

    // TC_OVER_002: payment and shipping info
    @Test
    public void TC_OVER_002_verifyPaymentAndShippingInfo() {
        String info = driver.findElement(By.className("summary_info")).getText();
        Assert.assertTrue(info.contains("SauceCard #31337"));
        Assert.assertTrue(info.contains("Free Pony Express Delivery"));
    }

    // TC_OVER_003: Finish button
    @Test
    public void TC_OVER_003_verifyFinishButton() {
        driver.findElement(By.id("finish")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-complete"));
    }

    // TC_OVER_004: Cancel button
    @Test
    public void TC_OVER_004_verifyCancelButton() {
        driver.findElement(By.id("cancel")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    // TC_OVER_005: tax = 8%
    @Test
    public void TC_OVER_005_verifyTaxIs8Percent() {
        double subtotal = money(driver.findElement(By.className("summary_subtotal_label")).getText());
        double tax = money(driver.findElement(By.className("summary_tax_label")).getText());
        Assert.assertEquals(tax, Math.round(subtotal * 0.08 * 100.0) / 100.0, 0.01);
    }

    // TC_OVER_006: promo code field
    @Test
    public void TC_OVER_006_verifyPromoCodeField() {
        Assert.assertTrue(driver.findElements(By.xpath("//input[contains(@placeholder,'romo')]")).size() > 0,
                "No promo code field");
    }

    // TC_OVER_007: back button after finishing order
    @Test
    public void TC_OVER_007_verifyBackButtonAfterOrder() {
        driver.findElement(By.id("finish")).click();
        driver.navigate().back();
        Assert.assertFalse(driver.getCurrentUrl().contains("checkout-step-two"));
    }

    // TC_OVER_008: mobile layout (375x667)
    @Test
    public void TC_OVER_008_verifyMobileLayout() {
        Map<String, Object> metrics = new HashMap<>();
        metrics.put("width", 375);
        metrics.put("height", 667);
        metrics.put("deviceScaleFactor", 2);
        metrics.put("mobile", true);
        ((ChromeDriver) driver).executeCdpCommand("Emulation.setDeviceMetricsOverride", metrics);
        Boolean overflow = (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return document.documentElement.scrollWidth > document.documentElement.clientWidth;");
        Assert.assertFalse(overflow, "Layout overflows on mobile view");
    }

    // TC_OVER_009: currency symbol
    @Test
    public void TC_OVER_009_verifyCurrencySymbol() {
        for (WebElement p : driver.findElements(By.className("inventory_item_price"))) {
            Assert.assertTrue(p.getText().startsWith("$"));
        }
        Assert.assertTrue(driver.findElement(By.className("summary_total_label")).getText().contains("$"));
    }

    // TC_OVER_010: item quantity shown next to each item
    @Test
    public void TC_OVER_010_verifyItemQuantity() {
        List<WebElement> quantities = driver.findElements(By.className("cart_quantity"));
        Assert.assertEquals(quantities.size(), 2);
        for (WebElement q : quantities) {
            Assert.assertEquals(q.getText(), "1");
        }
    }

    // TC_OVER_011: item title does not overflow its box
    @Test
    public void TC_OVER_011_verifyTitleNoOverflow() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        for (WebElement n : driver.findElements(By.className("inventory_item_name"))) {
            Boolean overflow = (Boolean) js.executeScript(
                    "return arguments[0].scrollWidth > arguments[0].clientWidth;", n);
            Assert.assertFalse(overflow, "Item title overflows its box");
        }
    }

    // TC_OVER_012: product thumbnails
    @Test
    public void TC_OVER_012_verifyThumbnails() {
        Assert.assertTrue(driver.findElements(By.cssSelector(".cart_item img")).size() > 0,
                "No product thumbnails on overview page");
    }

    // TC_OVER_013: item name link
    @Test
    public void TC_OVER_013_verifyItemNameLink() {
        driver.findElement(By.className("inventory_item_name")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory-item"));
    }

    // TC_OVER_014: page title
    @Test
    public void TC_OVER_014_verifyPageTitle() {
        Assert.assertEquals(driver.findElement(By.className("title")).getText(), "Checkout: Overview");
    }

    // TC_OVER_015: session timeout (simulated by deleting the session cookie)
    @Test
    public void TC_OVER_015_verifySessionTimeout() {
        driver.manage().deleteAllCookies();
        driver.navigate().refresh();
        Assert.assertFalse(driver.getCurrentUrl().contains("checkout-step-two"),
                "Overview is still accessible after session expired");
    }

    // TC_OVER_016: card number masked
    @Test
    public void TC_OVER_016_verifyCardIsMasked() {
        String info = driver.findElement(By.className("summary_info")).getText();
        Assert.assertTrue(info.contains("****"), "Card number is not masked");
    }

    // TC_OVER_017: shipping address shown
    @Test
    public void TC_OVER_017_verifyShippingAddress() {
        String info = driver.findElement(By.className("summary_info")).getText();
        Assert.assertTrue(info.contains("12345"), "Shipping address / zip is not displayed");
    }

    // TC_OVER_018: sum of item prices
    @Test
    public void TC_OVER_018_verifyItemsSum() {
        double sum = 0;
        for (WebElement p : driver.findElements(By.className("inventory_item_price"))) {
            sum += money(p.getText());
        }
        double subtotal = money(driver.findElement(By.className("summary_subtotal_label")).getText());
        Assert.assertEquals(sum, subtotal, 0.01);
    }

    // TC_OVER_019: load time under 2 seconds
    @Test
    public void TC_OVER_019_verifyLoadTime() {
        long start = System.currentTimeMillis();
        driver.navigate().refresh();
        long time = System.currentTimeMillis() - start;
        Assert.assertTrue(time < 2000, "Load time: " + time + " ms");
    }

    // TC_OVER_020: keyboard tab order
    @Test
    public void TC_OVER_020_verifyTabOrder() {
        driver.findElement(By.className("title")).click();
        List<String> visited = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            driver.switchTo().activeElement().sendKeys(Keys.TAB);
            visited.add(driver.switchTo().activeElement().getAttribute("id"));
        }
        Assert.assertTrue(visited.contains("cancel"), "Tab navigation skips the Cancel button");
        Assert.assertTrue(visited.contains("finish"), "Tab navigation skips the Finish button");
    }

    // TC_OVER_021: free item ($0.00)
    @Test
    public void TC_OVER_021_verifyZeroDollarItem() {
        throw new SkipException("Not automatable: SauceDemo has no free ($0.00) item");
    }

    // TC_OVER_022: network delay
    @Test
    public void TC_OVER_022_verifyNetworkDelay() {
        throw new SkipException("Not automatable here: needs network throttling tools");
    }

    // TC_OVER_023: ARIA label on summary
    @Test
    public void TC_OVER_023_verifyAriaLabels() {
        String aria = driver.findElement(By.className("summary_total_label")).getAttribute("aria-label");
        Assert.assertNotNull(aria, "Missing aria-label");
    }

    // TC_OVER_024: footer link opens in new tab
    @Test
    public void TC_OVER_024_verifyFooterLink() throws InterruptedException {
        WebElement link = driver.findElement(By.xpath("//a[contains(@href,'twitter') or contains(@href,'x.com')]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        Thread.sleep(2000);
        Assert.assertEquals(driver.getWindowHandles().size(), 2);
    }

    // TC_OVER_025: data persists after refresh
    @Test
    public void TC_OVER_025_verifyRefreshKeepsData() {
        driver.navigate().refresh();
        Assert.assertTrue(driver.findElement(By.className("summary_total_label")).getText().contains("$43.18"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}