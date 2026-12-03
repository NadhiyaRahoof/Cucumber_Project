Feature: Naukri web application Testing
@smoke
  Scenario: Valid credentials with sucessful login
    Given User is on Naukri login page
    When User must enters valid username "nadhiya.testtitans@gmail.com" in the username field
    And User must enters valid password "nadhi@naukri" in the password field
    When User must clicks on the login button
    Then User should be navigated to the  home page "Diya"


    @smoke
    Scenario: Profile update page
    Given User is on Naukri home page
    When User must clicks on the profile update button
    Then User should be navigated to the profile update page "Profile Update"


    @smoke
    Scenario: Resume upload in quick link
    Given User is on Naukri profile update page
    When User must click upload resume button in the quick link section
    And User must upload the resume from the local system
    Then user should be able to upload the resume successfully

    @smoke
    Scenario: Add employment details
    Given User is on profile update page
    When User must scroll down to the employment details section
    And User must click on the add employment details button
    And User must enter the employment details in the respective fields
    Then User should be able to add the employment details successfully





