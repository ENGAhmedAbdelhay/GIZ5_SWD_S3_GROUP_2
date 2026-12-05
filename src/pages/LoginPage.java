package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    By userNameInput = By.xpath("//input[@placeholder=\"Username\"]");
    By passwordInput = By.xpath("//input[@placeholder=\"Password\"]");
    By loginButton = By.xpath("//input[@type=\"submit\"]");
    By message = By.tagName("h3");
    By userInputXIcon = By.cssSelector("input#user-name + svg.error_icon path");
    By passwordInputXIcon = By.cssSelector("input#password + svg.error_icon path");
    By errorCloseButton = By.cssSelector(".error-button");
    By burgerMenuIcon = By.id("react-burger-menu-btn");
    By logoutElement = By.linkText("Logout");

    String expectedUserMessage = "Epic sadface: Username and password do not match any user in this service";

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver , Duration.ofSeconds(10));
    }

    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }
    public void enterUserName(String username){
        driver.findElement(userNameInput).sendKeys(username);
    }
    public void enterPassword(String password){
        driver.findElement(passwordInput).sendKeys(password);
    }
    public void clickLoginButton(){
        driver.findElement(loginButton).click();
    }
    public String getActualMessage(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(message)).getText();
    }
    public String getExpectedUserMessage(){
        return expectedUserMessage;
    }
    public boolean isOnInventoryPage() {
        return wait.until(ExpectedConditions.urlContains("inventory"));
    }
    public Boolean userNameFieldXIconDisapled() {
        return driver.findElement(userInputXIcon).isDisplayed();
    }
    public Boolean PasswordFieldXIconDisapled(){
        return driver.findElement(passwordInputXIcon).isDisplayed();
    }
    public void clickErrorCloseButton() {
        wait.until(ExpectedConditions.elementToBeClickable(errorCloseButton)).click();
    }
    public boolean isErrorMessageDisappeared() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(message));
    }
    public String getPasswordFieldType() {
        return driver.findElement(passwordInput).getDomAttribute("type");
    }
    public void navigateToUrl(String pathOrUrl) {
        if (pathOrUrl.startsWith("http")) {
            driver.get(pathOrUrl);
        } else {
            String normalizedPath = pathOrUrl.startsWith("/") ? pathOrUrl : "/" + pathOrUrl;
            driver.get("https://www.saucedemo.com" + normalizedPath);
        }
    }
    public void browserBackButton(){
        driver.navigate().back();
    }


    public void clickSidebarIcon(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(burgerMenuIcon)).click();
    }
    public void clickLogout() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutElement)).click();
    }

}
