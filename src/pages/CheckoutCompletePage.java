package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CheckoutCompletePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // SauceDemo Login & Checkout flow locators
    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By loginErrorMessage = By.cssSelector("[data-test='error']");

    private final By cartIcon = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By checkoutButton = By.id("checkout");
    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");

    // US-06 Order Confirmation locators
    private final By completeHeader = By.className("complete-header");
    private final By completeText = By.className("complete-text");
    private final By backHomeButton = By.id("back-to-products");
    private final By productsTitle = By.className("title");
    private final By burgerMenuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");

    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void login(String username, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput)).clear();
        driver.findElement(usernameInput).sendKeys(username);
        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public void addProductToCart(String productName) {
        String slug = productName.toLowerCase().replace(" ", "-");
        By addButton = By.id("add-to-cart-" + slug);
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public void completeOrder(String firstName, String lastName, String postalCode) {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(postalCodeInput).sendKeys(postalCode);
        driver.findElement(continueButton).click();
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(completeHeader));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getConfirmationHeader() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(completeHeader)).getText().trim();
    }

    public String getDispatchMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(completeText)).getText().trim();
    }

    public boolean isCartBadgeDisplayed() {
        List<WebElement> badges = driver.findElements(cartBadge);
        return !badges.isEmpty() && badges.get(0).isDisplayed();
    }

    public void clickBackHome() {
        wait.until(ExpectedConditions.elementToBeClickable(backHomeButton)).click();
    }

    public boolean isBackHomeButtonDisplayed() {
        List<WebElement> buttons = driver.findElements(backHomeButton);
        return !buttons.isEmpty() && buttons.get(0).isDisplayed();
    }

    public String getProductsPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productsTitle)).getText().trim();
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(burgerMenuButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    public void openOrderConfirmationUrlDirectly() {
        driver.get("https://www.saucedemo.com/checkout-complete.html");
    }

    public String getLoginErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginErrorMessage)).getText().trim();
    }
}