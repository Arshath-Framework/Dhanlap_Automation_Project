Feature: Check the functionality of Dhanlap web application

  @tag1
  Scenario: Check the combo screens with valid credentials
    Given Launch the dhanlapp webapplication
    And click sigin button in homepage
    And Enter the valid Sign in Mobile Number
    And Click the sendotp button
    And Enter the six digit mobile otp
    And click the verify button
    And user verify the name of the customer dashboard
    And user click continue loan
    And User Enter cas Otp and submit
    And user can see the combo screen