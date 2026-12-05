package steps;

import com.beust.ah.A;
import hooks.Hooks;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.LoginPage;
import pages.SauceDemoPage;

public class LoginSteps {

    SauceDemoPage sauceDemoPage;
    LoginPage loginPage;

    @Given("user is on the SauceDemo login page")
    public void userIsOnTheSauceDemoLoginPage() {
        loginPage = new LoginPage(Hooks.getDriver());
        Assert.assertTrue(loginPage.getCurrentUrl().contains("https://www.saucedemo.com/"));
    }

    @When("user enters username {string} and password {string}")
    public void userEntersUsernameAndPassword(String arg0, String arg1) {
        loginPage.enterUserName(arg0);
        loginPage.enterPassword(arg1);
    }

    @And("user clicks on the login button")
    public void userClicksOnTheLoginButton() {
        loginPage.clickLoginButton();
    }

    @Then("user should be redirected to the inventory page")
    public void userShouldBeRedirectedToTheInventoryPage() {
        Assert.assertTrue(loginPage.isOnInventoryPage());
    }

    @Then("user should see error message {string}")
    public void userShouldSeeErrorMessage(String arg0) {
        Assert.assertEquals(loginPage.getActualMessage() , arg0);
    }

    @Then("user should see an authentication error message")
    public void userShouldSeeAnAuthenticationErrorMessage() {
        Assert.assertEquals(loginPage.getActualMessage() , loginPage.getExpectedUserMessage());
    }

    @Then("red error icons and red border should be displayed on input fields")
    public void redErrorIconsAndRedBorderShouldBeDisplayedOnInputFields() {
        Assert.assertTrue(loginPage.userNameFieldXIconDisapled());
        Assert.assertTrue(loginPage.PasswordFieldXIconDisapled());
    }

    @And("user clicks the error close {string} button")
    public void userClicksTheErrorCloseButton(String arg0) {
        loginPage.clickErrorCloseButton();
    }

    @Then("the error message should disappear")
    public void theErrorMessageShouldDisappear() {
        Assert.assertTrue(loginPage.isErrorMessageDisappeared());
    }


    @When("unauthenticated user navigates directly to {string}")
    public void unauthenticatedUserNavigatesDirectlyTo(String arg0) {
        if (loginPage == null) {
            loginPage = new LoginPage(Hooks.getDriver());
        }
        loginPage.navigateToUrl(arg0);
    }

    @Then("user should be redirected to the login page with an error message")
    public void userShouldBeRedirectedToTheLoginPageWithAnErrorMessage() {
        Assert.assertTrue(loginPage.getActualMessage().contains("Epic sadface: You can only access '/inventory.html' when you are logged in."));
    }

    @When("user types {string} in the password field")
    public void userTypesInThePasswordField(String arg0) {
        loginPage.enterPassword(arg0);
    }

    @Then("the password field type attribute should be {string}")
    public void thePasswordFieldTypeAttributeShouldBe(String arg0) {
        Assert.assertEquals(loginPage.getPasswordFieldType(), arg0);
    }



    @Given("user is logged in as {string}")
    public void userIsLoggedInAs(String arg0) {
        loginPage.enterUserName(arg0);
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
    }

    @When("user logs out from the application")
    public void userLogsOutFromTheApplication() {
        loginPage.clickSidebarIcon();
        loginPage.clickLogout();

    }

    @And("user clicks the browser Back button")
    public void userClicksTheBrowserBackButton() {
        if (loginPage == null) {
            loginPage = new LoginPage(Hooks.getDriver());
        }
        loginPage.browserBackButton();
    }

    @Then("user should remain on the login page and not access inventory")
    public void userShouldRemainOnTheLoginPageAndNotAccessInventory() {
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("inventory"), "User should not access inventory after logout!");
        Assert.assertEquals(currentUrl, "https://www.saucedemo.com/");
    }

    @Then("user should be redirected to the login page on next action")
    public void userShouldBeRedirectedToTheLoginPageOnNextAction() {
        Assert.assertTrue(loginPage.isOnInventoryPage());
    }

    @Then("user should eventually be redirected to the inventory page")
    public void userShouldEventuallyBeRedirectedToTheInventoryPage() {
        Assert.assertTrue(loginPage.isOnInventoryPage());
    }

}
