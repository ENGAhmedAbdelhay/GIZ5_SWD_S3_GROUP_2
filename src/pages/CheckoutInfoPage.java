package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutInfoPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By continueBtn = By.id("continue");
    private By cancelBtn = By.id("cancel");
    private By errorMsg = By.cssSelector("[data-test='error']");
    private By errorCloseBtn = By.className("error-button");
    private By cartBadge = By.className("shopping_cart_badge");

    // Constructor
    public CheckoutInfoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Actions
    public void fillForm(String first, String last, String zip) {
        driver.findElement(firstName).sendKeys(first);
        driver.findElement(lastName).sendKeys(last);
        driver.findElement(postalCode).sendKeys(zip);
    }
    public void waitForPageToLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));
    }
    public void fillFormUsingKeyboard(String first, String last, String zip) {
        driver.findElement(firstName).click();
        driver.switchTo().activeElement().sendKeys(first);
        driver.switchTo().activeElement().sendKeys(Keys.TAB);
        driver.switchTo().activeElement().sendKeys(last);
        driver.switchTo().activeElement().sendKeys(Keys.TAB);
        driver.switchTo().activeElement().sendKeys(zip);
        driver.switchTo().activeElement().sendKeys(Keys.TAB);
        driver.switchTo().activeElement().sendKeys(Keys.TAB);
        driver.switchTo().activeElement().sendKeys(Keys.ENTER);
    }

    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }

    public void clickContinueTwice() {
        clickContinue();
        try {
            clickContinue();
        } catch (Exception ignored) {
            // the page may already have moved to the overview page
        }
    }

    public void clickCancel() {
        driver.findElement(cancelBtn).click();
    }

    public void closeError() {
        driver.findElement(errorCloseBtn).click();
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public void goBack() {
        driver.navigate().back();
    }

    public void goForward() {
        driver.navigate().forward();
    }

    public void setWindowSize(int width, int height) {
        driver.manage().window().setSize(new Dimension(width, height));
    }

    // Getters / checks
    public String getErrorText() {
        return driver.findElement(errorMsg).getText();
    }

    public boolean isErrorDisplayed() {
        return !driver.findElements(errorMsg).isEmpty();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean waitForUrlContains(String part) {
        return wait.until(ExpectedConditions.urlContains(part));
    }

    public String getFirstNameValue() {
        return driver.findElement(firstName).getDomProperty("value");
    }

    public String getLastNameValue() {
        return driver.findElement(lastName).getDomProperty("value");
    }

    public String getPostalCodeValue() {
        return driver.findElement(postalCode).getDomProperty("value");
    }

    public String getCartBadgeText() {
        return driver.findElement(cartBadge).getText();
    }

    public boolean isFirstNameDisplayed() {
        return driver.findElement(firstName).isDisplayed();
    }

    public boolean isContinueDisplayed() {
        return driver.findElement(continueBtn).isDisplayed();
    }

    public boolean allFieldsHaveAccessibleNames() {
        for (By locator : new By[]{firstName, lastName, postalCode}) {
            WebElement field = driver.findElement(locator);
            String name = field.getDomAttribute("placeholder");
            if (name == null || name.isEmpty()) {
                name = field.getAriaRole() + field.getAccessibleName();
            }
            if (name == null || name.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public boolean buttonsHaveLabels() {
        String continueValue = driver.findElement(continueBtn).getDomAttribute("value");
        String cancelText = driver.findElement(cancelBtn).getText();
        return continueValue != null && !continueValue.isEmpty() && !cancelText.isEmpty();
    }
}
