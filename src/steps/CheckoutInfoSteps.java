package steps;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.CartPage;
import pages.CheckoutInfoPage;
import pages.InventoryPage;

public class CheckoutInfoSteps {

    InventoryPage inventoryPage;
    CartPage cartPage;
    CheckoutInfoPage checkoutPage;
    String badgeBefore;

    @Given("user adds the backpack to the cart")
    public void userAddsTheBackpackToTheCart() {
        inventoryPage = new InventoryPage(Hooks.getDriver());
        inventoryPage.addBackpackToCart();
    }

    @Given("user opens the cart and proceeds to checkout")
    public void userOpensTheCartAndProceedsToCheckout() {
        inventoryPage.openCart();
        cartPage = new CartPage(Hooks.getDriver());
        cartPage.clickCheckout();
        checkoutPage = new CheckoutInfoPage(Hooks.getDriver());
        checkoutPage.waitForPageToLoad();
    }

    @When("user fills the checkout form with first name {string}, last name {string} and postal code {string}")
    public void userFillsTheCheckoutForm(String first, String last, String zip) {
        checkoutPage.fillForm(first, last, zip);
    }

    @When("user fills all the fields with {int} characters")
    public void userFillsAllTheFieldsWithCharacters(int length) {
        checkoutPage.fillForm("A".repeat(length), "A".repeat(length), "1".repeat(length));
    }

    @When("user completes the form using the keyboard only with first name {string}, last name {string} and postal code {string}")
    public void userCompletesTheFormUsingTheKeyboardOnly(String first, String last, String zip) {
        checkoutPage.fillFormUsingKeyboard(first, last, zip);
    }

    @When("user clicks continue")
    public void userClicksContinue() {
        checkoutPage.clickContinue();
    }

    @When("user clicks continue twice")
    public void userClicksContinueTwice() {
        checkoutPage.clickContinueTwice();
    }

    @When("user clicks cancel")
    public void userClicksCancel() {
        checkoutPage.clickCancel();
    }

    @When("user closes the checkout error message")
    public void userClosesTheCheckoutErrorMessage() {
        checkoutPage.closeError();
    }

    @When("user navigates back in the browser")
    public void userNavigatesBackInTheBrowser() {
        checkoutPage.goBack();
    }

    @When("user navigates forward in the browser")
    public void userNavigatesForwardInTheBrowser() {
        checkoutPage.goForward();
    }

    @When("user refreshes the page")
    public void userRefreshesThePage() {
        checkoutPage.refreshPage();
    }

    @When("user notes the cart badge count")
    public void userNotesTheCartBadgeCount() {
        badgeBefore = checkoutPage.getCartBadgeText();
    }

    @When("user sets the browser window size to {int} by {int}")
    public void userSetsTheBrowserWindowSize(int width, int height) {
        checkoutPage.setWindowSize(width, height);
    }

    @Then("user should be on the checkout overview page")
    public void userShouldBeOnTheCheckoutOverviewPage() {
        Assert.assertTrue(checkoutPage.getCurrentUrl().contains("checkout-step-two"));
    }

    @Then("user should be on the checkout information page")
    public void userShouldBeOnTheCheckoutInformationPage() {
        Assert.assertTrue(checkoutPage.getCurrentUrl().contains("checkout-step-one"));
    }

    @Then("user should be on the cart page")
    public void userShouldBeOnTheCartPage() {
        checkoutPage.waitForUrlContains("cart");
        Assert.assertTrue(checkoutPage.getCurrentUrl().contains("cart"));
    }

    @Then("user should see checkout error message {string}")
    public void userShouldSeeCheckoutErrorMessage(String expectedError) {
        Assert.assertEquals(checkoutPage.getErrorText(), expectedError);
    }

    @Then("checkout error message should be displayed")
    public void checkoutErrorMessageShouldBeDisplayed() {
        Assert.assertTrue(checkoutPage.isErrorDisplayed());
    }

    @Then("checkout error message should not be displayed")
    public void checkoutErrorMessageShouldNotBeDisplayed() {
        Assert.assertFalse(checkoutPage.isErrorDisplayed());
    }

    @Then("user should see an error or move to the overview page")
    public void userShouldSeeAnErrorOrMoveToTheOverviewPage() {
        Assert.assertTrue(checkoutPage.isErrorDisplayed()
                || checkoutPage.getCurrentUrl().contains("checkout-step-two"));
    }

    @Then("the first name should be {string}")
    public void theFirstNameShouldBe(String expected) {
        Assert.assertEquals(checkoutPage.getFirstNameValue(), expected);
    }

    @Then("the postal code should be {string}")
    public void thePostalCodeShouldBe(String expected) {
        Assert.assertEquals(checkoutPage.getPostalCodeValue(), expected);
    }

    @Then("the cart badge count should be unchanged")
    public void theCartBadgeCountShouldBeUnchanged() {
        Assert.assertEquals(checkoutPage.getCartBadgeText(), badgeBefore);
    }

    @Then("all form fields should have accessible names")
    public void allFormFieldsShouldHaveAccessibleNames() {
        Assert.assertTrue(checkoutPage.allFieldsHaveAccessibleNames());
    }

    @Then("continue and cancel buttons should have visible labels")
    public void continueAndCancelButtonsShouldHaveVisibleLabels() {
        Assert.assertTrue(checkoutPage.buttonsHaveLabels());
    }

    @Then("the first name field and continue button should be displayed")
    public void theFirstNameFieldAndContinueButtonShouldBeDisplayed() {
        Assert.assertTrue(checkoutPage.isFirstNameDisplayed());
        Assert.assertTrue(checkoutPage.isContinueDisplayed());
    }
}
