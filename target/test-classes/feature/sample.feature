Feature: Login functionality

  @Smoke
  Scenario: Successful login with valid credentials
    Given user is on Website
    And user get title
    When user click on login button
