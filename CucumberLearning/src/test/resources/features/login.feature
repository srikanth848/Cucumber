Feature: User Login

  Scenario: Successful Login with Valid Credentials
    Given User is on OpenCart Application Login Page
    When User enters valid username and password (UserName="FirstLastUser1@gmail.com", Password="User@1")
    And User clicks on the Login button
    Then User is redirected to My Account Page