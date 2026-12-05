@Checkout
Feature: Checkout Information Page on SauceDemo

  Background:
    Given user is on the SauceDemo login page
    And user is logged in as "standard_user"
    And user adds the backpack to the cart
    And user opens the cart and proceeds to checkout

  @TC_CHECK_003 @Smoke
  Scenario: Valid data goes to the overview page
    When user fills the checkout form with first name "Jane", last name "Moh" and postal code "10001"
    And user clicks continue
    Then user should be on the checkout overview page

  @Validation @Regression
  Scenario Outline: Validation shows the correct error message
    When user fills the checkout form with first name "<first>", last name "<last>" and postal code "<zip>"
    And user clicks continue
    Then user should see checkout error message "<error>"
    Examples:
      | first | last | zip   | error                          |
      |       | Moh  | 10001 | Error: First Name is required  |
      | Jane  |      | 10001 | Error: Last Name is required   |
      | Jane  | Moh  |       | Error: Postal Code is required |
      |       |      |       | Error: First Name is required  |
      |       |      | 10001 | Error: First Name is required  |

  @TC_CHECK_010 @Regression
  Scenario: First name with only spaces is rejected
    When user fills the checkout form with first name "   ", last name "Doe" and postal code "10001"
    And user clicks continue
    Then user should be on the checkout information page

  @TC_CHECK_011 @Regression
  Scenario: Last name with only spaces is rejected
    When user fills the checkout form with first name "Jane", last name "   " and postal code "10001"
    And user clicks continue
    Then user should be on the checkout information page

  @TC_CHECK_012 @Regression
  Scenario: Postal code with only spaces is rejected
    When user fills the checkout form with first name "Jane", last name "Moh" and postal code "   "
    And user clicks continue
    Then user should be on the checkout information page

  @TC_CHECK_021 @Regression
  Scenario: Error message can be closed
    When user clicks continue
    Then checkout error message should be displayed
    When user closes the checkout error message
    Then checkout error message should not be displayed

  @TC_CHECK_022 @Regression
  Scenario: Cancel returns to the cart
    When user clicks cancel
    Then user should be on the cart page

  @Regression
  Scenario Outline: Valid inputs go to the overview page
    When user fills the checkout form with first name "<first>", last name "<last>" and postal code "<zip>"
    And user clicks continue
    Then user should be on the checkout overview page

    Examples:
      | first      | last   | zip      |
      | Anne-Marie | O'Neil | 10001    |
      | مي         | حسين   | 11511    |
      | Jane       | Moh    | SW1A 1AA |
      | Jane       | Moh    | 01234    |

  @TC_CHECK_015_016_017 @Regression
  Scenario: Very long input does not crash the page
    When user fills all the fields with 256 characters
    And user clicks continue
    Then user should see an error or move to the overview page

  @TC_CHECK_009 @Regression
  Scenario: Spaces around first name are trimmed
    When user fills the checkout form with first name "  Jane  ", last name "Moh" and postal code "10001"
    And user clicks continue
    Then user should be on the checkout overview page

  @TC_CHECK_020 @Regression
  Scenario: Entered values remain after an error
    When user fills the checkout form with first name "mai", last name "" and postal code "10501"
    And user clicks continue
    Then checkout error message should be displayed
    And the first name should be "mai"
    And the postal code should be "10501"

  @TC_CHECK_025
  Scenario: Double click on continue does not break the page
    When user fills the checkout form with first name "Jane", last name "Doe" and postal code "10001"
    And user clicks continue twice
    Then user should be on the checkout overview page

  @TC_CHECK_030
  Scenario: Browser back and forward from checkout
    When user navigates back in the browser
    Then user should be on the cart page
    When user navigates forward in the browser
    Then user should be on the checkout information page

  @TC_CHECK_023
  Scenario: Cart badge is not changed by entering info
    When user notes the cart badge count
    And user fills the checkout form with first name "Jane", last name "Moh" and postal code "10001"
    Then the cart badge count should be unchanged
    When user clicks cancel
    Then user should be on the cart page
    And the cart badge count should be unchanged

  @TC_CHECK_024
  Scenario: Refresh on checkout clears the fields
    When user fills the checkout form with first name "mai", last name "hussein" and postal code "17654"
    And user refreshes the page
    Then user should be on the checkout information page
    And the first name should be ""

  @TC_CHECK_026
  Scenario: Keyboard only completion
    When user completes the form using the keyboard only with first name "Jane", last name "Moh" and postal code "10001"
    Then user should be on the checkout overview page

  @TC_CHECK_027
  Scenario: Fields have accessible names
    Then all form fields should have accessible names
    And continue and cancel buttons should have visible labels

  @TC_CHECK_028_029
  Scenario Outline: Page works on different viewports
    When user sets the browser window size to <width> by <height>
    Then the first name field and continue button should be displayed
    When user clicks continue
    Then checkout error message should be displayed
    Examples:
      | width | height |
      | 375   | 667    |
      | 1440  | 900    |

