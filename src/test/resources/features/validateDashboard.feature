Feature: After successful login  validate Dashboard page

  @smoke
  Scenario: Validate Dashboard page.
    Given The user has launched url "https://saucedemo.com"
    When The user has entered the credentials
      | Valid username | Valid Password |
      | standard_user | secret_sauce |
    And The user has clicked on the login button
    Then The user should be land on the "Products" Dashboard page

