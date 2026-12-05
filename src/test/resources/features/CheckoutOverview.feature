Feature: Checkout Overview Page Validation

  Background:
    Given the user is on the Checkout Overview page with Backpack and Bike Light

  Scenario: TC_OVER_001 Verify price calculation
    Then the item total should be "$39.98"
    And the tax should be "$3.20"
    And the grand total should be "$43.18"

  Scenario: TC_OVER_002 Verify payment and shipping info
    Then the payment info should show "SauceCard #31337"
    And the shipping info should show "Free Pony Express Delivery!"

  Scenario: TC_OVER_003 Verify the Finish button functionality
    When the user clicks the Finish button
    Then the user should be redirected to the order confirmation page

  Scenario: TC_OVER_004 Verify the Cancel button functionality
    When the user clicks the Cancel button
    Then the user should be redirected to the Products page

  Scenario: TC_OVER_005 Verify page title
    Then the page title should be "Checkout: Overview"

  Scenario: TC_OVER_006 Verify data persists after refresh
    When the user refreshes the page
    Then the grand total should be "$43.18"