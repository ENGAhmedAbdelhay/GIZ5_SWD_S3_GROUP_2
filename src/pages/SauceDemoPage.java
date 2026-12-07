package pages;

import org.openqa.selenium.WebDriver;

public class SauceDemoPage {
    WebDriver driver;

    public SauceDemoPage(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage goToLoginPage(){
        return new LoginPage(driver);
    }

    public LogoutPage goToLogoutPage(){
        return new LogoutPage(driver);
    }

}
