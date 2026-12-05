package steps;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.testng.Assert;
import pages.CheckoutPage;

public class CheckoutSteps {

    CheckoutPage checkoutPage;

    @Given("the user is on the Checkout Overview page with Backpack and Bike Light")
    public void user_on_checkout_overview_page() {
        Hooks.driver.findElement(By.id("user-name")).sendKeys("standard_user");
        Hooks.driver.findElement(By.id("password")).sendKeys("secret_sauce");
        Hooks.driver.findElement(By.id("login-button")).click();

        Hooks.driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        Hooks.driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        Hooks.driver.findElement(By.className("shopping_cart_link")).click();
        Hooks.driver.findElement(By.id("checkout")).click();

        Hooks.driver.findElement(By.id("first-name")).sendKeys("Hager");
        Hooks.driver.findElement(By.id("last-name")).sendKeys("Test");
        Hooks.driver.findElement(By.id("postal-code")).sendKeys("12345");
        Hooks.driver.findElement(By.id("continue")).click();

        checkoutPage = new CheckoutPage(Hooks.driver);
    }

    @Then("the item total should be {string}")
    public void item_total_should_be(String expected) {
        Assert.assertTrue(checkoutPage.getItemTotal().contains(expected));
    }

    @Then("the tax should be {string}")
    public void tax_should_be(String expected) {
        Assert.assertTrue(checkoutPage.getTax().contains(expected));
    }

    @Then("the grand total should be {string}")
    public void grand_total_should_be(String expected) {
        Assert.assertTrue(checkoutPage.getGrandTotal().contains(expected));
    }

    @Then("the payment info should show {string}")
    public void payment_info_should_show(String expected) {
        Assert.assertTrue(checkoutPage.getPaymentInfo().contains(expected));
    }

    @Then("the shipping info should show {string}")
    public void shipping_info_should_show(String expected) {
        Assert.assertTrue(checkoutPage.getShippingInfo().contains(expected));
    }

    @When("the user clicks the Finish button")
    public void click_finish() {
        checkoutPage.clickFinish();
    }

    @Then("the user should be redirected to the order confirmation page")
    public void redirected_to_confirmation() {
        Assert.assertTrue(Hooks.driver.getCurrentUrl().contains("checkout-complete"));
    }

    @When("the user clicks the Cancel button")
    public void click_cancel() {
        checkoutPage.clickCancel();
    }

    @Then("the user should be redirected to the Products page")
    public void redirected_to_products() {
        Assert.assertTrue(Hooks.driver.getCurrentUrl().contains("inventory"));
    }

    @Then("the page title should be {string}")
    public void page_title_should_be(String expected) {
        Assert.assertEquals(checkoutPage.getTitle(), expected);
    }

    @When("the user refreshes the page")
    public void refresh_page() {
        Hooks.driver.navigate().refresh();
    }
}