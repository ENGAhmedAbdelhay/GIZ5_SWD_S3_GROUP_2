package steps;

import io.cucumber.java.en.*;
import hooks.Hooks;
import pages.CheckoutPage;

public class CheckoutSteps {

    CheckoutPage checkoutPage;

    private void checkEquals(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected: " + expected + " but was: " + actual);
        }
    }

    private void checkTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Expected true but was false");
        }
    }

    @Given("the user is on the Checkout Overview page with Backpack and Bike Light")
    public void user_is_on_overview_page() {
        checkoutPage = new CheckoutPage(Hooks.driver);
        checkoutPage.goToCheckoutOverview();
    }

    @Then("the item total should be {string}")
    public void verify_item_total(String expected) {
        checkEquals(expected, checkoutPage.getItemTotal());
    }

    @Then("the tax should be {string}")
    public void verify_tax(String expected) {
        checkEquals(expected, checkoutPage.getTax());
    }

    @Then("the grand total should be {string}")
    public void verify_grand_total(String expected) {
        checkEquals(expected, checkoutPage.getGrandTotal());
    }

    @Then("the payment info should show {string}")
    public void verify_payment(String expected) {
        checkEquals(expected, checkoutPage.getPaymentInfo());
    }

    @Then("the shipping info should show {string}")
    public void verify_shipping(String expected) {
        checkEquals(expected, checkoutPage.getShippingInfo());
    }

    @When("the user clicks the Finish button")
    public void click_finish() {
        checkoutPage.clickFinish();
    }

    @Then("the user should be redirected to the order confirmation page")
    public void verify_confirmation_page() {
        checkTrue(checkoutPage.isOnConfirmationPage());
    }

    @When("the user clicks the Cancel button")
    public void click_cancel() {
        checkoutPage.clickCancel();
    }

    @Then("the user should be redirected to the Products page")
    public void verify_products_page() {
        checkTrue(checkoutPage.isOnProductsPage());
    }

    @Then("the page title should be {string}")
    public void verify_title(String expected) {
        checkEquals(expected, checkoutPage.getTitle());
    }

    @When("the user refreshes the page")
    public void refresh_page() {
        checkoutPage.refreshPage();
    }
}