package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInfoPage {

    private WebDriver driver;

    // Locators
    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By continueBtn = By.id("continue");
    private By cancelBtn = By.id("cancel");
    private By errorMsg = By.cssSelector("[data-test='error']");

    // Constructor
    public CheckoutInfoPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void fillForm(String first, String last, String zip) {
        driver.findElement(firstName).sendKeys(first);
        driver.findElement(lastName).sendKeys(last);
        driver.findElement(postalCode).sendKeys(zip);
    }

    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }

    public void clickCancel() {
        driver.findElement(cancelBtn).click();
    }

    public String getErrorText() {
        return driver.findElement(errorMsg).getText();
    }
    public boolean isErrorDisplayed() {
        return !driver.findElements(errorMsg).isEmpty();
    }

    public void closeError() {
        driver.findElement(By.className("error-button")).click();
    }
}
