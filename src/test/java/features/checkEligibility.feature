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
    And User Enter Kfintech Otp and submit
    And User can see the Check Eligibility Homepage
    And user click Get Details button
	And user can see the combo screen
