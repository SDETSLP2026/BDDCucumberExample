@UI

Feature: As a user of application I want to validate login functionality

  Background: Common Steps
    And user has entered username "standard_user" and password "secret_sauce"
    And The user has clicked on the login button

  @sample @chrome
  Scenario: Validate Products on Dashboard
#    Given user has launched url "https://www.saucedemo.com/"
#    And user has entered username "standard_user" and password "secret_sauce"
#    And The user has clicked on the login button
    Then The user should be land on the "Products" Dashboard page

  @sample @chrome
  Scenario: Validate Sauce Labs Backpack on Dashboard
#    Given user has launched url "https://www.saucedemo.com/"
#    And user has entered username "standard_user" and password "secret_sauce"
#    And The user has clicked on the login button
    Then The user should verify "Sauce Labs Backpack" Dashboard page
