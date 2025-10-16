Feature: SauceDemo E2E Flow Automation
  Application: https://www.saucedemo.com/

  @LoginValidation
  Scenario: Successful login validation
    Given the user launches the SauceDemo website
    When the login page is displayed
    And the user logs in with username "standard_user" and password "secret_sauce"
    Then the user should be redirected to the Products page
    And the page title should be "Products"

  @CheckoutFlow
  Scenario: Add products to cart and complete checkout
    Given the user is logged in with username "standard_user" and password "secret_sauce"
    When the user adds any two products to the cart
    Then the cart badge should show "2"
    When the user proceeds to checkout
    And enters details:
      | FirstName | LastName | PostalCode |
      | John      | Doe      | 12345      |
    And completes the purchase
    Then the confirmation message should be "Thank you for your order!"

  @NegativeLogin
  Scenario: Invalid login attempt
    Given the user launches the SauceDemo website
    When the user logs in with username "invalid_user" and password "wrong_password"
    Then an error message "Epic sadface: Username and password do not match any user in this service" should appear



