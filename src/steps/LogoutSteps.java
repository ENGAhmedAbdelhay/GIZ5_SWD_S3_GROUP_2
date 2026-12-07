package steps;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.LogoutPage;

public class LogoutSteps {

    LogoutPage logoutPage;

    private LogoutPage getLogoutPage() {
        if (logoutPage == null) {
            logoutPage = new LogoutPage(Hooks.getDriver());
        }
        return logoutPage;
    }

    @Then("user should be on the login page")
    public void userShouldBeOnTheLoginPage() {
        Assert.assertTrue(getLogoutPage().isOnLoginPage(), "User should be on the login page!");
    }

    @When("user opens the cart page")
    public void userOpensTheCartPage() {
        getLogoutPage().openCartPage();
    }

    @Then("user should see a login required message for {string}")
    public void userShouldSeeALoginRequiredMessageFor(String path) {
        String basePath = path.split("\\?")[0];
        String expectedPart = "Epic sadface: You can only access '" + basePath + "' when you are logged in.";
        Assert.assertTrue(
                getLogoutPage().getActualErrorMessage().contains(expectedPart),
                "Expected error message to contain: " + expectedPart + " but got: " + getLogoutPage().getActualErrorMessage()
        );
    }

    @When("user opens the details page of {string}")
    public void userOpensTheDetailsPageOf(String productName) {
        getLogoutPage().openProductDetails(productName);
    }

    @When("user adds {string} to the cart")
    public void userAddsToTheCart(String productName) {
        getLogoutPage().addProductToCart(productName);
    }

    @And("user clicks the checkout button")
    public void userClicksTheCheckoutButton() {
        getLogoutPage().clickCheckoutButton();
    }

    @And("user enters checkout information {string} {string} and {string}")
    public void userEntersCheckoutInformationAnd(String firstName, String lastName, String postalCode) {
        getLogoutPage().enterCheckoutInformation(firstName, lastName, postalCode);
    }

    @And("user clicks the continue button")
    public void userClicksTheContinueButton() {
        getLogoutPage().clickContinueButton();
    }

    @And("user clicks the finish button")
    public void userClicksTheFinishButton() {
        getLogoutPage().clickFinishButton();
    }

    @When("user opens the burger menu")
    public void userOpensTheBurgerMenu() {
        getLogoutPage().clickSidebarIcon();
    }

    @Then("the logout option should be displayed")
    public void theLogoutOptionShouldBeDisplayed() {
        Assert.assertTrue(getLogoutPage().isLogoutOptionDisplayed(), "Logout option should be displayed!");
    }

    @And("user closes the burger menu")
    public void userClosesTheBurgerMenu() {
        getLogoutPage().closeBurgerMenu();
    }

    @Then("the burger menu should be closed")
    public void theBurgerMenuShouldBeClosed() {
        Assert.assertTrue(getLogoutPage().isBurgerMenuClosed(), "Burger menu should be closed!");
    }

    @And("user should still be on the products page")
    public void userShouldStillBeOnTheProductsPage() {
        Assert.assertTrue(getLogoutPage().isOnProductsPage(), "User should still be on the products page!");
    }

    @Then("the username and password fields should be empty")
    public void theUsernameAndPasswordFieldsShouldBeEmpty() {
        Assert.assertEquals(getLogoutPage().getUsernameFieldValue(), "");
        Assert.assertEquals(getLogoutPage().getPasswordFieldValue(), "");
    }

    @Then("the cart badge should show {string}")
    public void theCartBadgeShouldShow(String expectedCount) {
        Assert.assertEquals(getLogoutPage().getCartBadgeCount(), expectedCount);
    }

    @And("no error message should be displayed")
    public void noErrorMessageShouldBeDisplayed() {
        Assert.assertFalse(getLogoutPage().isErrorMessageDisplayed(), "No error message should be displayed!");
    }

    @And("the cart should be empty")
    public void theCartShouldBeEmpty() {
        Assert.assertTrue(getLogoutPage().isCartEmpty(), "Cart should be empty!");
    }

    @When("user opens the burger menu using the keyboard")
    public void userOpensTheBurgerMenuUsingTheKeyboard() {
        getLogoutPage().openBurgerMenuWithKeyboard();
    }

    @And("user selects the logout option using the keyboard")
    public void userSelectsTheLogoutOptionUsingTheKeyboard() {
        getLogoutPage().selectLogoutWithKeyboard();
    }

    @And("user double clicks the logout option")
    public void userDoubleClicksTheLogoutOption() {
        getLogoutPage().doubleClickLogout();
    }

    @And("user clicks the browser Back button {int} times")
    public void userClicksTheBrowserBackButtonTimes(int times) {
        getLogoutPage().browserBackMultipleTimes(times);
    }

    @Then("no protected page should be displayed")
    public void noProtectedPageShouldBeDisplayed() {
        String currentUrl = getLogoutPage().getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("inventory"), "Inventory page should not be displayed!");
        Assert.assertFalse(currentUrl.contains("cart"), "Cart page should not be displayed!");
        Assert.assertFalse(currentUrl.contains("checkout"), "Checkout page should not be displayed!");
        Assert.assertEquals(currentUrl, "https://www.saucedemo.com/");
    }

    @And("user refreshes the page")
    public void userRefreshesThePage() {
        getLogoutPage().refreshPage();
    }

    @When("user opens the site in a second tab")
    public void userOpensTheSiteInASecondTab() {
        getLogoutPage().openSiteInSecondTab();
    }

    @And("user switches to the first tab")
    public void userSwitchesToTheFirstTab() {
        getLogoutPage().switchToTab(0);
    }

    @And("user switches to the second tab")
    public void userSwitchesToTheSecondTab() {
        getLogoutPage().switchToTab(1);
    }
}
