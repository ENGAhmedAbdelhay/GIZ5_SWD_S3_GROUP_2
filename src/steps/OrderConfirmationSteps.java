package steps;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.CheckoutCompletePage;

public class OrderConfirmationSteps {
    private final CheckoutCompletePage checkoutCompletePage;

    public OrderConfirmationSteps() {
        this.checkoutCompletePage = new CheckoutCompletePage(Hooks.getDriver());
    }

    @Given("the user is logged in as {string} with password {string}")
    public void theUserIsLoggedInAsWithPassword(String username, String password) {
        checkoutCompletePage.login(username, password);
    }

    @Given("the user has completed an order with product {string} using {string} {string} and zip {string}")
    public void theUserHasCompletedAnOrderWithProduct(String product, String firstName, String lastName, String zip) {
        checkoutCompletePage.addProductToCart(product);
        checkoutCompletePage.completeOrder(firstName, lastName, zip);
    }

    @Given("the user has completed an order with products {string} and {string} using {string} {string} and zip {string}")
    public void theUserHasCompletedAnOrderWithTwoProducts(String firstProduct, String secondProduct, String firstName, String lastName, String zip) {
        checkoutCompletePage.addProductToCart(firstProduct);
        checkoutCompletePage.addProductToCart(secondProduct);
        checkoutCompletePage.completeOrder(firstName, lastName, zip);
    }

    @When("the user views the Order Confirmation page")
    public void theUserViewsTheOrderConfirmationPage() {
        Assert.assertTrue(checkoutCompletePage.getCurrentUrl().endsWith("checkout-complete.html"));
    }

    @Then("the page URL should end with {string}")
    public void thePageUrlShouldEndWith(String expectedEnding) {
        Assert.assertTrue(
                checkoutCompletePage.getCurrentUrl().endsWith(expectedEnding),
                "Expected URL to end with '" + expectedEnding + "' but got: " + checkoutCompletePage.getCurrentUrl()
        );
    }

    @Then("the confirmation header should be {string}")
    public void theConfirmationHeaderShouldBe(String expectedHeader) {
        Assert.assertEquals(checkoutCompletePage.getConfirmationHeader(), expectedHeader);
    }

    @Then("the dispatch message should be {string}")
    public void theDispatchMessageShouldBe(String expectedMessage) {
        Assert.assertEquals(checkoutCompletePage.getDispatchMessage(), expectedMessage);
    }

    @When("the user checks the cart icon on the Order Confirmation page")
    public void theUserChecksTheCartIconOnTheOrderConfirmationPage() {
        Assert.assertTrue(checkoutCompletePage.getCurrentUrl().endsWith("checkout-complete.html"));
    }

    @Then("the cart badge should not be displayed")
    public void theCartBadgeShouldNotBeDisplayed() {
        Assert.assertFalse(checkoutCompletePage.isCartBadgeDisplayed(), "Cart badge should not be displayed after order completion.");
    }

    @When("the user clicks the {string} button")
    public void theUserClicksTheButton(String buttonName) {
        if (buttonName.equalsIgnoreCase("Back Home")) {
            checkoutCompletePage.clickBackHome();
        }
    }

    @Then("the user should be navigated to the Products page")
    public void theUserShouldBeNavigatedToTheProductsPage() {
        Assert.assertTrue(checkoutCompletePage.getCurrentUrl().contains("inventory.html"));
        Assert.assertEquals(checkoutCompletePage.getProductsPageTitle(), "Products");
    }

    @When("the user refreshes the Order Confirmation page")
    public void theUserRefreshesTheOrderConfirmationPage() {
        checkoutCompletePage.refreshPage();
    }

    @Then("the {string} button should be displayed")
    public void theButtonShouldBeDisplayed(String buttonName) {
        if (buttonName.equalsIgnoreCase("Back Home")) {
            Assert.assertTrue(checkoutCompletePage.isBackHomeButtonDisplayed(), "Back Home button should be displayed.");
        }
    }

    @Given("the user logs out from the application")
    public void theUserLogsOutFromTheApplication() {
        checkoutCompletePage.logout();
    }

    @When("the user opens the Order Confirmation page URL directly")
    public void theUserOpensTheOrderConfirmationPageUrlDirectly() {
        checkoutCompletePage.openOrderConfirmationUrlDirectly();
    }

    @Then("the login error message should contain {string}")
    public void theLoginErrorMessageShouldContain(String expectedText) {
        Assert.assertTrue(
                checkoutCompletePage.getLoginErrorMessage().contains(expectedText),
                "Expected error message to contain '" + expectedText + "' but got: " + checkoutCompletePage.getLoginErrorMessage()
        );
    }
}