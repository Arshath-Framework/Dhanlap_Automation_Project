Feature: Check the functionality of Dhanlap web application

  @tag1
  Scenario: Check the combo screens with valid credentials
    Given Launch the dhanlapp webapplication
    And click Getloan button in homepage
    And Enter the valid Sign up Mobile Number
    And tick the checkbox agree to ark neo finance
    And Click the sendotp button	
    And Enter the six digit mobile sign up otp
    And click the verify button
    And Enter the valid Sign up email id
    And Click the sendotp button	
    And Enter the six digit email otp
    And click the verify button
    And click the lamf check Eligibility button
    And click the Get started button in welcome page
    And Enter the valid personal details
    And click the proceed button in homepage
    And verify the check loan Eligibility page
    And click the get my portfolio button
    And Enter the valid MFcentral otp and click next
    And Enter the valid Kfintech otp and click verify Otp
    And user can see the combo screen