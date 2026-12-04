package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import pages.CheckoutInfoPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class CheckoutInfoTests extends BaseTest {

    @Test
    public void TC_CHECK_003_validData_goesToOverview() {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.fillForm("Jane", "Moh", "10001");
        page.clickContinue();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
    }

    @DataProvider(name = "validationData")
    public Object[][] validationData() {
        return new Object[][] {
                {"",     "Moh", "10001", "Error: First Name is required"},
                {"Jane", "",    "10001", "Error: Last Name is required"},
                {"Jane", "Moh", "", "Error: Postal Code is required"},
                {"",     "",    "",  "Error: First Name is required"},
                {"",  "",    "10001", "Error: First Name is required"}
        };
    }

    @Test(dataProvider = "validationData")
    public void validation_showsCorrectError(String first, String last, String zip, String expectedError) {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.fillForm(first, last, zip);
        page.clickContinue();

        Assert.assertEquals(page.getErrorText(), expectedError);
    }
    @Test
    public void TC_CHECK_010_firstNameOnlySpaces_isRejected() {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.fillForm("   ", "Doe", "10001");
        page.clickContinue();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
    }

    @Test
    public void TC_CHECK_011_lastNameOnlySpaces_isRejected() {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.fillForm("Jane", "   ", "10001");
        page.clickContinue();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
    }

    @Test
    public void TC_CHECK_012_zipOnlySpaces_isRejected() {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.fillForm("Jane", "Moh", "   ");
        page.clickContinue();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
    }
    @Test
    public void TC_CHECK_021_errorCanBeClosed() {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.clickContinue();
        Assert.assertTrue(page.isErrorDisplayed());

        page.closeError();
        Assert.assertFalse(page.isErrorDisplayed());
    }

    @Test
    public void TC_CHECK_022_cancel_returnsToCart() {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.clickCancel();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("cart"));
        Assert.assertTrue(driver.getCurrentUrl().contains("cart"));
    }
    @DataProvider(name = "validNamesData")
    public Object[][] validNamesData() {
        return new Object[][] {

                {"Anne-Marie", "O'Neil", "10001"},
                {"مي", "حسين", "11511"},
                {"Jane", "Moh", "SW1A 1AA"},
                {"Jane", "Moh", "01234"}
        };
    }

    @Test(dataProvider = "validNamesData")
    public void validInputs_goToOverview(String first, String last, String zip) {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.fillForm(first, last, zip);
        page.clickContinue();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
    }

    @Test
    public void TC_CHECK_015_longFirstName_doesNotCrash() {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.fillForm("A".repeat(256), "Doe", "10001");
        page.clickContinue();

        Assert.assertTrue(page.isErrorDisplayed() || driver.getCurrentUrl().contains("checkout-step-two"));
    }

    @Test
    public void TC_CHECK_016_longLastName_doesNotCrash() {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.fillForm("Jane", "A".repeat(256), "10001");
        page.clickContinue();

        Assert.assertTrue(page.isErrorDisplayed() || driver.getCurrentUrl().contains("checkout-step-two"));
    }

    @Test
    public void TC_CHECK_017_longZip_doesNotCrash() {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.fillForm("Jane", "Moh", "1".repeat(256));
        page.clickContinue();

        Assert.assertTrue(page.isErrorDisplayed() || driver.getCurrentUrl().contains("checkout-step-two"));
    }
    @Test
    public void TC_CHECK_009_spacesAroundFirstName_areTrimmed() {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.fillForm("  Jane  ", "Moh", "10001");
        page.clickContinue();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
    }

    @Test
    public void TC_CHECK_020_valuesRemainAfterError() {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.fillForm("mai", "", "10501");
        page.clickContinue();

        Assert.assertTrue(page.isErrorDisplayed());
        Assert.assertEquals(driver.findElement(By.id("first-name")).getDomProperty("value"), "mai");
        Assert.assertEquals(driver.findElement(By.id("postal-code")).getDomProperty("value"), "10501");
    }

    @Test
    public void TC_CHECK_025_doubleClickContinue_doesNotBreak() {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.fillForm("Jane", "Doe", "10001");
        page.clickContinue();
        try {
            page.clickContinue();
        } catch (Exception ignored) {

        }

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
    }

    @Test
    public void TC_CHECK_030_browserBack_fromCheckout() {
        driver.navigate().back();
        Assert.assertTrue(driver.getCurrentUrl().contains("cart"));

        driver.navigate().forward();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
    }
    @Test
    public void TC_CHECK_023_cartBadgeNotChangedByEnteringInfo() {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        String badgeBefore = driver.findElement(By.className("shopping_cart_badge")).getText();

        page.fillForm("Jane", "Moh", "10001");

        String badgeAfter = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(badgeAfter, badgeBefore);

        page.clickCancel();
        Assert.assertTrue(driver.getCurrentUrl().contains("cart"));
        Assert.assertEquals(driver.findElement(By.className("shopping_cart_badge")).getText(), badgeBefore);
    }

    @Test
    public void TC_CHECK_024_refreshOnCheckout_staysOnCheckoutAndClearsFields() {
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        page.fillForm("mai", "hussein", "17654");
        driver.navigate().refresh();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
        Assert.assertTrue(driver.findElement(By.id("first-name")).getDomProperty("value").isEmpty());
    }
    @Test
    public void TC_CHECK_026_keyboardOnlyCompletion() {
        driver.findElement(By.id("first-name")).click();
        driver.switchTo().activeElement().sendKeys("Jane");
        driver.switchTo().activeElement().sendKeys(Keys.TAB);
        driver.switchTo().activeElement().sendKeys("Moh");
        driver.switchTo().activeElement().sendKeys(Keys.TAB);
        driver.switchTo().activeElement().sendKeys("10001");
        driver.switchTo().activeElement().sendKeys(Keys.TAB);
        driver.switchTo().activeElement().sendKeys(Keys.TAB);
        driver.switchTo().activeElement().sendKeys(Keys.ENTER);

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
    }

    @Test
    public void TC_CHECK_027_fieldsHaveAccessibleNames() {
        String[] ids = {"first-name", "last-name", "postal-code"};
        for (String id : ids) {
            WebElement field = driver.findElement(By.id(id));
            String name = field.getDomAttribute("placeholder");
            if (name == null || name.isEmpty()) {
                name = field.getAriaRole() + field.getAccessibleName();
            }
            Assert.assertFalse(name == null || name.isEmpty(), "No accessible name for " + id);
        }
        Assert.assertFalse(driver.findElement(By.id("continue")).getDomAttribute("value").isEmpty());
        Assert.assertFalse(driver.findElement(By.id("cancel")).getText().isEmpty());
    }

    @Test
    public void TC_CHECK_028_mobileViewport() {
        driver.manage().window().setSize(new Dimension(375, 667));
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        Assert.assertTrue(driver.findElement(By.id("first-name")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("continue")).isDisplayed());

        page.clickContinue();
        Assert.assertTrue(page.isErrorDisplayed());
    }

    @Test
    public void TC_CHECK_029_desktopViewport() {
        driver.manage().window().setSize(new Dimension(1440, 900));
        CheckoutInfoPage page = new CheckoutInfoPage(driver);

        Assert.assertTrue(driver.findElement(By.id("first-name")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("continue")).isDisplayed());

        page.clickContinue();
        Assert.assertTrue(page.isErrorDisplayed());
    }
}
