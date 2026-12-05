package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By userNameField = By.id("user-name");
    By passwordField = By.id("password");
    By loginButton = By.id("login-button");
    By backpackAddBtn = By.id("add-to-cart-sauce-labs-backpack");
    By bikeLightAddBtn = By.id("add-to-cart-sauce-labs-bike-light");
    By cartLink = By.className("shopping_cart_link");
    By checkoutButton = By.id("checkout");
    By firstNameField = By.id("first-name");
    By lastNameField = By.id("last-name");
    By postalCodeField = By.id("postal-code");
    By continueButton = By.id("continue");
    By itemTotalLabel = By.className("summary_subtotal_label");
    By taxLabel = By.className("summary_tax_label");
    By totalLabel = By.className("summary_total_label");
    By paymentInfoLabel = By.className("summary_value_label");
    By finishButton = By.id("finish");
    By cancelButton = By.id("cancel");
    By titleLabel = By.className("title");

    private void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    private void type(By locator, String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(text);
    }

    public void goToCheckoutOverview() {
        driver.get("https://www.saucedemo.com/");
        type(userNameField, "standard_user");
        type(passwordField, "secret_sauce");
        click(loginButton);
        click(backpackAddBtn);
        click(bikeLightAddBtn);
        click(cartLink);
        click(checkoutButton);
        type(firstNameField, "Hager");
        type(lastNameField, "Test");
        type(postalCodeField, "12345");
        click(continueButton);
    }

    public String getItemTotal() {
        return driver.findElement(itemTotalLabel).getText().replace("Item total: ", "");
    }

    public String getTax() {
        return driver.findElement(taxLabel).getText().replace("Tax: ", "");
    }

    public String getGrandTotal() {
        return driver.findElement(totalLabel).getText().replace("Total: ", "");
    }

    public String getPaymentInfo() {
        return driver.findElement(paymentInfoLabel).getText();
    }

    public String getShippingInfo() {
        return driver.findElements(paymentInfoLabel).get(1).getText();
    }

    public void clickFinish() {
        click(finishButton);
    }

    public void clickCancel() {
        click(cancelButton);
    }

    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(titleLabel)).getText();
    }

    public boolean isOnConfirmationPage() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.urlContains("checkout-complete"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isOnProductsPage() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.urlContains("inventory"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }
}