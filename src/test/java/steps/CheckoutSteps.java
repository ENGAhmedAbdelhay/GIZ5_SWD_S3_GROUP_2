package steps;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.testng.Assert;
import pages.CheckoutPage;

public class CheckoutSteps {

    CheckoutPage checkoutPage;

    @Given("the user is on the Checkout Overview page with Backpack and Bike Light")
    public void user_is_on_checkout_overview_page() {
        checkoutPage = new CheckoutPage(Hooks.driver);
        Hooks.driver.get("https://www.saucedemo.com/");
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
    }

    @Then("the item total should be {string}")
    public void verify_item_total(String expected) {
        Assert.assertEquals(checkoutPage.getItemTotal(), expected);
    }

    @Then("the tax should be {string}")
    public void verify_tax(String expected) {
        Assert.assertEquals(checkoutPage.getTax(), expected);
    }

    @Then("the grand total should be {string}")
    public void verify_grand_total(String expected) {
        Assert.assertEquals(checkoutPage.getTotal(), expected);
    }

    @Then("the payment info should be {string}")
    public void verify_payment(String expected) {
        Assert.assertEquals(checkoutPage.getPaymentInfo(), expected);
    }

    @Then("the shipping info should show {string}")
    public void verify_shipping(String expected) {
        Assert.assertEquals(checkoutPage.getShippingInfo(), expected);
    }

    @When("the user clicks Finish button")
    public void user_clicks_finish() {
        checkoutPage.clickFinish();
    }

    @Then("the user should be redirected to the order confirmation page")
    public void verify_redirect_to_confirmation() {
        Assert.assertTrue(Hooks.driver.getCurrentUrl().contains("checkout-complete"));
    }

    @When("the user clicks Cancel button")
    public void user_clicks_cancel() {
        checkoutPage.clickCancel();
    }

    @Then("the user should be redirected to the Products page")
    public void verify_redirect_to_products() {
        Assert.assertTrue(Hooks.driver.getCurrentUrl().contains("inventory"));
    }

    @Then("the page title should be {string}")
    public void verify_title(String expected) {
        Assert.assertEquals(checkoutPage.getTitle(), expected);
    }

    @When("the user refreshes the page")
    public void user_refreshes_page() {
        Hooks.driver.navigate().refresh();
        checkoutPage = new CheckoutPage(Hooks.driver);
    }
}