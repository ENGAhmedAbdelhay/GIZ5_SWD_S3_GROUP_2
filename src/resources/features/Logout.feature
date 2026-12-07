Feature: User Logout and Session Handling on SauceDemo

  Background:
    Given user is on the SauceDemo login page

  @TC_LOGOUT_001 @Smoke
  Scenario: Verify user can logout from burger menu on Products page
    Given user is logged in as "standard_user"
    When user logs out from the application
    Then user should be on the login page

  @TC_LOGOUT_002 @Regression
  Scenario: Verify user can logout from Cart page
    Given user is logged in as "standard_user"
    When user opens the cart page
    And user logs out from the application
    Then user should be on the login page

  @TC_LOGOUT_003 @Security
  Scenario: Verify Products page link cannot be opened after logout
    Given user is logged in as "standard_user"
    When user logs out from the application
    And unauthenticated user navigates directly to "/inventory.html"
    Then user should see a login required message for "/inventory.html"

  @TC_LOGOUT_004 @Security
  Scenario: Verify browser back button does not open protected page after logout
    Given user is logged in as "standard_user"
    When user logs out from the application
    And user clicks the browser Back button
    Then user should remain on the login page and not access inventory

  @TC_LOGOUT_005 @Regression
  Scenario: Verify user can logout from product detail page
    Given user is logged in as "standard_user"
    When user opens the details page of "Sauce Labs Backpack"
    And user logs out from the application
    Then user should be on the login page

  @TC_LOGOUT_006 @Regression
  Scenario: Verify user can logout from Checkout Information page
    Given user is logged in as "standard_user"
    When user adds "Sauce Labs Backpack" to the cart
    And user opens the cart page
    And user clicks the checkout button
    And user logs out from the application
    Then user should be on the login page

  @TC_LOGOUT_007 @Regression
  Scenario: Verify user can logout from Checkout Overview page
    Given user is logged in as "standard_user"
    When user adds "Sauce Labs Backpack" to the cart
    And user opens the cart page
    And user clicks the checkout button
    And user enters checkout information "Ahmed" "Ali" and "12345"
    And user clicks the continue button
    And user logs out from the application
    Then user should be on the login page

  @TC_LOGOUT_008 @Regression
  Scenario: Verify user can logout from Order Confirmation page
    Given user is logged in as "standard_user"
    When user adds "Sauce Labs Backpack" to the cart
    And user opens the cart page
    And user clicks the checkout button
    And user enters checkout information "Ahmed" "Ali" and "12345"
    And user clicks the continue button
    And user clicks the finish button
    And user logs out from the application
    Then user should be on the login page

  @TC_LOGOUT_009 @Smoke
  Scenario: Verify Logout option is displayed in burger menu
    Given user is logged in as "standard_user"
    When user opens the burger menu
    Then the logout option should be displayed

  @TC_LOGOUT_010
  Scenario: Verify closing burger menu with X button does not logout user
    Given user is logged in as "standard_user"
    When user opens the burger menu
    And user closes the burger menu
    Then the burger menu should be closed
    And user should still be on the products page

  @TC_LOGOUT_011 @Regression
  Scenario: Verify Username and Password boxes are empty after logout
    Given user is logged in as "standard_user"
    When user logs out from the application
    Then the username and password fields should be empty

  @TC_LOGOUT_012 @Regression
  Scenario: Verify user can logout when cart has products
    Given user is logged in as "standard_user"
    When user adds "Sauce Labs Backpack" to the cart
    And user adds "Sauce Labs Bike Light" to the cart
    Then the cart badge should show "2"
    When user logs out from the application
    Then user should be on the login page
    And no error message should be displayed

  @TC_LOGOUT_013 @Smoke
  Scenario: Verify same user can login again after logout
    Given user is logged in as "standard_user"
    When user logs out from the application
    And user enters username "standard_user" and password "secret_sauce"
    And user clicks on the login button
    Then user should be redirected to the inventory page

  @TC_LOGOUT_014 @Regression
  Scenario: Verify different user can login after logout
    Given user is logged in as "standard_user"
    When user logs out from the application
    And user enters username "problem_user" and password "secret_sauce"
    And user clicks on the login button
    Then user should be redirected to the inventory page
    And the cart should be empty

  @TC_LOGOUT_015
  Scenario: Verify user can logout using keyboard only
    Given user is logged in as "standard_user"
    When user opens the burger menu using the keyboard
    And user selects the logout option using the keyboard
    Then user should be on the login page

  @TC_LOGOUT_016
  Scenario: Verify double click on Logout does not cause an error
    Given user is logged in as "standard_user"
    When user opens the burger menu
    And user double clicks the logout option
    Then user should be on the login page

  @TC_LOGOUT_017 @Security
  Scenario: Verify Cart page link cannot be opened after logout
    Given user is logged in as "standard_user"
    When user logs out from the application
    And unauthenticated user navigates directly to "/cart.html"
    Then user should see a login required message for "/cart.html"

  @TC_LOGOUT_018 @Security
  Scenario: Verify Checkout Information page link cannot be opened after logout
    Given user is logged in as "standard_user"
    When user logs out from the application
    And unauthenticated user navigates directly to "/checkout-step-one.html"
    Then user should see a login required message for "/checkout-step-one.html"

  @TC_LOGOUT_019 @Security
  Scenario: Verify Checkout Overview page link cannot be opened after logout
    Given user is logged in as "standard_user"
    When user logs out from the application
    And unauthenticated user navigates directly to "/checkout-step-two.html"
    Then user should see a login required message for "/checkout-step-two.html"

  @TC_LOGOUT_020 @Security
  Scenario: Verify Order Confirmation page link cannot be opened after logout
    Given user is logged in as "standard_user"
    When user logs out from the application
    And unauthenticated user navigates directly to "/checkout-complete.html"
    Then user should see a login required message for "/checkout-complete.html"

  @TC_LOGOUT_021 @Security
  Scenario: Verify product detail page link cannot be opened after logout
    Given user is logged in as "standard_user"
    When user logs out from the application
    And unauthenticated user navigates directly to "/inventory-item.html?id=4"
    Then user should see a login required message for "/inventory-item.html?id=4"

  @TC_LOGOUT_022 @Security
  Scenario: Verify browser back button many times does not show protected pages after logout
    Given user is logged in as "standard_user"
    When user opens the cart page
    And user clicks the checkout button
    And user logs out from the application
    And user clicks the browser Back button 3 times
    Then no protected page should be displayed

  @TC_LOGOUT_023
  Scenario: Verify refreshing Login page after logout keeps user logged out
    Given user is logged in as "standard_user"
    When user logs out from the application
    And user refreshes the page
    Then user should be on the login page

  @TC_LOGOUT_024 @Security
  Scenario: Verify old tab cannot be used after logout from another tab
    Given user is logged in as "standard_user"
    When user opens the site in a second tab
    And user switches to the first tab
    And user logs out from the application
    And user switches to the second tab
    And user adds "Sauce Labs Backpack" to the cart
    And user opens the cart page
    Then user should be on the login page

  @TC_LOGOUT_025 @Regression
  Scenario: Verify user can logout after refreshing the page
    Given user is logged in as "standard_user"
    When user refreshes the page
    And user logs out from the application
    Then user should be on the login page
