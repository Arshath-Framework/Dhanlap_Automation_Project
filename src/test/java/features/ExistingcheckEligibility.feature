Feature: Check the functionality of Dhanlap web application

  @tag1
  Scenario: Check the combo screens with valid credentials
    Given Launch the dhanlapp webapplication
    And click the Check Eligibility link
    And Enter the valid Mobile Number
    And Enter the Valid Pan Number
    And Click the GetOtp button
    And Enter the six digit otp
    And User click submit btn
    And verify is a existing user
    And user click go to dashboard
    And user verify the name of the customer dashboard
    And user click continue loan
    And User Enter cas Otp and submit
    And user can see the combo screen
    