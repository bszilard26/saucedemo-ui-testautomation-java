Feature: Login functionality

  Scenario: Valid login with standard user
    Given I am on the SauceDemo login page
    When I login with username "standard_user" and password "secret_sauce"
    Then I should be redirected to the products page
