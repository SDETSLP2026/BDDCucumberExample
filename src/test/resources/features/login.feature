@UI
Feature: As a user of the application I want to validate the login functionality.

#  @FirstTestCase
#  Scenario: Validate login functionality with valid credentials.
#    Given The user has launched url "https://saucedemo.com"
#    When The user has entered the credentials
#      | UserName | Password |
#      | standard_user | secret_sauce |
#    And The user has clicked on the login button
#    Then The user should be land on the "Products" Dashboard page

#  Scenario: Validate login functionality with invalid credentials.
#    Given The user has launched url "https://saucedemo.com"
#    When The user has entered the credentials
#      | Invalid username | Invalid Password |
#      | standard_user | sample |
#    And The user has clicked on the login button
#    Then The user should be land on the "Products" Dashboard page

# =======================================================================================
  @sample @chrome @designPatterns
  Scenario: Validate login functionality with valid credentials
#    Given user has launched url "https://www.saucedemo.com/"
    And user has entered username "standard_user" and password "secret_sauce"
    And The user has clicked on the login button
    Then The user should be land on the "Products" Dashboard page

  @sample @firefox
  Scenario: Validate login functionality with valid credentials
#    Given user has launched url "https://www.saucedemo.com/"
    And user has entered username "standard_user" and password "secret_sauce"
    And The user has clicked on the login button
    Then The user should be land on the "Products" Dashboard page

#  Scenario: Validate login functionality with invalid credentials
#    Given user has launched url "https://www.saucedemo.com/"
#    And user has entered username "standard_user" and password "sample"
#    And User click on Login
#    Then user verify "Products" on Dashboard

  @ScenarioOutlineExample
  Scenario Outline: Validate login functionality
    Given The user has launched url "https://saucedemo.com"
    And user has entered username "<UserName>" and password "<Password>"
    And The user has clicked on the login button
    Then The user should be land on the "Products" Dashboard page
    Examples:
      | UserName      | Password     |
      | standard_user | secret_sauce |
      | standard_user | sample       |

  @ScenarioOutlineDataTable
  Scenario Outline: Validate login functionality
    Given The user has launched url "https://saucedemo.com"
    When The user has entered the credentials
      | UserName   | Password   |
      | <UserName> | <Password> |
    And The user has clicked on the login button
    Then The user should be land on the "Products" Dashboard page
    Examples:
      | UserName      | Password     |
      | standard_user | secret_sauce |
      | standard_user | sample       |


  @DataTableMap
  Scenario: Validate login functionality
    Given The user has launched url "https://saucedemo.com"
#    And user has entered username "<UserName>" and password "<Password>"
    When The user has entered the credentials
      | UserName      | Password     |
      | standard_user | secret_sauce |
    And The user has clicked on the login button
    Then The user should be land on the "Products" Dashboard page


  @DataTableList
  Scenario: Validate login functionality
    Given The user has launched url "https://saucedemo.com"
#    And user has entered username "<UserName>" and password "<Password>"
    When The user has entered the credentials
      | UserName      | Password     |
      | standard_user | secret_sauce |
    And The user has clicked on the login button
    Then The user should be land on the "Products" Dashboard page