Feature: Checkout Overview page

  Background:
    Given the user is on the Checkout Overview page with Backpack and Bike Light

  Scenario: TC_OVER_001 Verify item total, tax and grand total
    Then the item total should be "$39.98"
    And the tax should be "$3.20"
    And the grand total should be "$43.18"

  Scenario: TC_OVER_002 Verify payment and shipping info
    Then the payment info should show "SauceCard #31337"
    And the shipping info should show "Free Pony Express Delivery"

  Scenario: TC_OVER_003 Verify Finish button completes the order
    When the user clicks the Finish button
    Then the user should be redirected to the order confirmation page

  Scenario: TC_OVER_004 Verify Cancel button returns to Products page
    When the user clicks the Cancel button
    Then the user should be redirected to the Products page

  Scenario: TC_OVER_014 Verify page title heading text
    Then the page title should be "Checkout: Overview"

  Scenario: TC_OVER_025 Verify data persistence on page refresh
    When the user refreshes the page
    Then the grand total should be "$43.18"