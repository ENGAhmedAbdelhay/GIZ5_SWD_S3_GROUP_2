Feature: User Login Functionality on SauceDemo

  Background:
    Given user is on the SauceDemo login page

  @TC_LOGIN_01 @Smoke
  Scenario: Login with valid credentials
    When user enters username "standard_user" and password "secret_sauce"
    And user clicks on the login button
    Then user should be redirected to the inventory page

  @TC_LOGIN_02 @Regression
  Scenario: Login with invalid password
    When user enters username "standard_user" and password "wrong_password"
    And user clicks on the login button
    Then user should see error message "Epic sadface: Username and password do not match any user in this service"

  @TC_LOGIN_03 @Regression
  Scenario: Verify error message when username is less than 5 characters
    When user enters username "user" and password "secret_sauce"
    And user clicks on the login button
    Then user should see an authentication error message

  @TC_LOGIN_04 @Regression
  Scenario: Login with empty password field
    When user enters username "standard_user" and password ""
    And user clicks on the login button
    Then user should see error message "Epic sadface: Password is required"

  @TC_LOGIN_05 @Regression
  Scenario: Login with empty username field
    When user enters username "" and password "secret_sauce"
    And user clicks on the login button
    Then user should see error message "Epic sadface: Username is required"

  @TC_LOGIN_06 @Regression
  Scenario: Login with locked out user account
    When user enters username "locked_out_user" and password "secret_sauce"
    And user clicks on the login button
    Then user should see error message "Epic sadface: Sorry, this user has been locked out."

  @TC_LOGIN_07
  Scenario: Verify red error indicators on invalid credentials
    When user enters username "invalid_user" and password "invalid_pass"
    And user clicks on the login button
    Then red error icons and red border should be displayed on input fields

  @TC_LOGIN_08
  Scenario: Clear input fields using clear (X) icon
    When user enters username "invalid_user" and password "invalid_pass"
    And user clicks on the login button
    And user clicks the error close "X" button
    Then the error message should disappear


  @TC_LOGIN_09 @Regression
  Scenario: Login with both fields empty
    When user clicks on the login button
    Then user should see error message "Epic sadface: Username is required"

  @TC_LOGIN_10 @Regression
  Scenario: Verify Username field is case sensitive
    When user enters username "Standard_User" and password "secret_sauce"
    And user clicks on the login button
    Then user should see error message "Epic sadface: Username and password do not match any user in this service"

  @TC_LOGIN_11 @Regression
  Scenario: Verify Password field is case sensitive
    When user enters username "standard_user" and password "Secret_Sauce"
    And user clicks on the login button
    Then user should see error message "Epic sadface: Username and password do not match any user in this service"

  @TC_LOGIN_12 @Security
  Scenario: Verify restriction on direct access to inventory page without login
    When unauthenticated user navigates directly to "/inventory.html"
    Then user should be redirected to the login page with an error message


  @TC_LOGIN_13 @Security
  Scenario: Verify password field masking during input
    When user types "secret_sauce" in the password field
    Then the password field type attribute should be "password"


  @TC_LOGIN_14 @Regression
  Scenario: Verify leading/trailing spaces handling in Username field
    When user enters username " standard_user " and password "secret_sauce"
    And user clicks on the login button
    Then user should see error message "Epic sadface: Username and password do not match any user in this service"


  @TC_LOGIN_15
  Scenario: Verify protection against SQL Injection in login fields
    When user enters username "' OR '1'='1" and password "' OR '1'='1"
    And user clicks on the login button
    Then user should see error message "Epic sadface: Username and password do not match any user in this service"

  @TC_LOGIN_16
  Scenario: Verify back button security after user logs out
    Given user is logged in as "standard_user"
    When user logs out from the application
    And user clicks the browser Back button
    Then user should remain on the login page and not access inventory


  @TC_LOGIN_17 @Regression
  Scenario: Login with problem_user account
    When user enters username "problem_user" and password "secret_sauce"
    And user clicks on the login button
    Then user should be redirected to the inventory page

  @TC_LOGIN_18
  Scenario: Login with performance_glitch_user account
    When user enters username "performance_glitch_user" and password "secret_sauce"
    And user clicks on the login button
    Then user should eventually be redirected to the inventory page

