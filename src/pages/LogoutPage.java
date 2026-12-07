package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class LogoutPage {
    WebDriver driver;
    WebDriverWait wait;

    By userNameInput = By.xpath("//input[@placeholder=\"Username\"]");
    By passwordInput = By.xpath("//input[@placeholder=\"Password\"]");
    By loginButton = By.xpath("//input[@type=\"submit\"]");
    By errorMessage = By.tagName("h3");

    By burgerMenuIcon = By.id("react-burger-menu-btn");
    By burgerMenuCloseButton = By.id("react-burger-cross-btn");
    By burgerMenuWrap = By.className("bm-menu-wrap");
    By logoutElement = By.id("logout_sidebar_link");

    By cartIcon = By.className("shopping_cart_link");
    By cartBadge = By.className("shopping_cart_badge");
    By productsTitle = By.className("title");

    By checkoutButton = By.id("checkout");
    By firstNameInput = By.id("first-name");
    By lastNameInput = By.id("last-name");
    By postalCodeInput = By.id("postal-code");
    By continueButton = By.id("continue");
    By finishButton = By.id("finish");

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isOnLoginPage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton)).isDisplayed()
                && driver.getCurrentUrl().equals("https://www.saucedemo.com/");
    }

    public void openCartPage() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    public String getActualErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }

    public boolean isErrorMessageDisplayed() {
        List<WebElement> errors = driver.findElements(errorMessage);
        return !errors.isEmpty() && errors.get(0).isDisplayed();
    }

    public void openProductDetails(String productName) {
        By productLink = By.xpath("//div[contains(@class,'inventory_item_name') and text()='" + productName + "']");
        wait.until(ExpectedConditions.elementToBeClickable(productLink)).click();
    }

    public void addProductToCart(String productName) {
        String slug = productName.toLowerCase().replace(" ", "-");
        By addButton = By.id("add-to-cart-" + slug);
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public void clickCheckoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }

    public void enterCheckoutInformation(String firstName, String lastName, String postalCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(postalCodeInput).sendKeys(postalCode);
    }

    public void clickContinueButton() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public void clickFinishButton() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
    }

    public void clickSidebarIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(burgerMenuIcon)).click();
    }

    public boolean isLogoutOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutElement)).isDisplayed();
    }

    public void closeBurgerMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(burgerMenuCloseButton)).click();
    }

    public boolean isBurgerMenuClosed() {
        return wait.until(ExpectedConditions.attributeToBe(burgerMenuWrap, "aria-hidden", "true"));
    }

    public boolean isOnProductsPage() {
        return wait.until(ExpectedConditions.urlContains("inventory.html"))
                && wait.until(ExpectedConditions.visibilityOfElementLocated(productsTitle)).getText().equals("Products");
    }

    public String getUsernameFieldValue() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(userNameInput)).getDomProperty("value");
    }

    public String getPasswordFieldValue() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).getDomProperty("value");
    }

    public String getCartBadgeCount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
    }

    public boolean isCartEmpty() {
        return driver.findElements(cartBadge).isEmpty();
    }

    public void openBurgerMenuWithKeyboard() {
        wait.until(ExpectedConditions.elementToBeClickable(burgerMenuIcon)).sendKeys(Keys.ENTER);
    }

    public void selectLogoutWithKeyboard() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutElement)).sendKeys(Keys.ENTER);
    }

    public void doubleClickLogout() {
        WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(logoutElement));
        new Actions(driver).doubleClick(logout).perform();
    }

    public void browserBackMultipleTimes(int times) {
        for (int i = 0; i < times; i++) {
            driver.navigate().back();
        }
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public void openSiteInSecondTab() {
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.saucedemo.com/inventory.html");
    }

    public void switchToTab(int tabIndex) {
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabIndex));
    }
}
