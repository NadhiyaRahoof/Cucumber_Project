Feature: Facebook login page Testing
    @smoke
  Scenario: Valid credentials with successful login
    Given User is on Facebook login page
    When User must enters valid username "<username>" in the username field
    And User must enters valid password "<password>" in the password field
    When User must clicks on the login button
    Then User should be navigated to the home page "<home_page>"

    Scenario: Invalid credentials with unsuccessful login
    Given User is on Facebook login page
    When User must enters invalid username "<username>" in the username field
    And User must enters invalid password "<password>" in the password field
    When User must clicks on the login button
    But User should not be navigated to the home page "<home_page>"
