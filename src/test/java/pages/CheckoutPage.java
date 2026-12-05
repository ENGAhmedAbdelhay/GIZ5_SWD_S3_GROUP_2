package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    By itemTotal = By.className("summary_subtotal_label");
    By tax = By.className("summary_tax_label");
    By grandTotal = By.className("summary_total_label");
    By paymentInfo = By.cssSelector("[data-test='payment-info-value']");
    By shippingInfo = By.cssSelector("[data-test='shipping-info-value']");
    By finishButton = By.id("finish");
    By cancelButton = By.id("cancel");
    By title = By.className("title");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getItemTotal() {
        return driver.findElement(itemTotal).getText();
    }

    public String getTax() {
        return driver.findElement(tax).getText();
    }

    public String getGrandTotal() {
        return driver.findElement(grandTotal).getText();
    }

    public String getPaymentInfo() {
        return driver.findElement(paymentInfo).getText();
    }

    public String getShippingInfo() {
        return driver.findElement(shippingInfo).getText();
    }

    public String getTitle() {
        return driver.findElement(title).getText();
    }

    public void clickFinish() {
        driver.findElement(finishButton).click();
    }

    public void clickCancel() {
        driver.findElement(cancelButton).click();
    }
}