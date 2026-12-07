Feature: Order Confirmation (US-06)
  As a logged-in user on SauceDemo
  I want to verify the Order Confirmation page after completing a checkout
  So that I can be sure my order succeeded, cart is cleared, and navigation works properly

  Background:
    Given the user is logged in as "standard_user" with password "secret_sauce"

  Scenario: Verify confirmation header, dispatch message, and URL after order completion
    Given the user has completed an order with product "Sauce Labs Backpack" using "Test" "User" and zip "12345"
    When the user views the Order Confirmation page
    Then the page URL should end with "checkout-complete.html"
    And the confirmation header should be "Thank you for your order!"
    And the dispatch message should be "Your order has been dispatched, and will arrive just as fast as the pony can get there!"

  Scenario: Verify cart badge is cleared after completing an order
    Given the user has completed an order with products "Sauce Labs Backpack" and "Sauce Labs Bike Light" using "Test" "User" and zip "12345"
    When the user checks the cart icon on the Order Confirmation page
    Then the cart badge should not be displayed

  Scenario: Verify Back Home button redirects to Products page and resets cart state
    Given the user has completed an order with product "Sauce Labs Backpack" using "Test" "User" and zip "12345"
    When the user clicks the "Back Home" button
    Then the user should be navigated to the Products page
    And the cart badge should not be displayed

  Scenario: Verify page elements remain displayed after browser refresh
    Given the user has completed an order with product "Sauce Labs Backpack" using "Test" "User" and zip "12345"
    When the user refreshes the Order Confirmation page
    Then the confirmation header should be "Thank you for your order!"
    And the "Back Home" button should be displayed

  Scenario: Verify direct access to Order Confirmation page without login is blocked
    Given the user logs out from the application
    When the user opens the Order Confirmation page URL directly
    Then the login error message should contain "You can only access '/checkout-complete.html' when you are logged in"