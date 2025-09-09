package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import base.BaseClass;
import helper.JavascriptHelper;
import helper.WaitHelper;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import pages.CheckEligibility_Obj;
import pages.Retailflow_Obj;
import utilities.ConfigReader;

public class CheckEligibility extends BaseClass {

	WebDriver driver = BaseClass.getDriver();
	WaitHelper waithelper = new WaitHelper(driver);
	JavascriptHelper javascripthelper = new JavascriptHelper(driver);
	CheckEligibility_Obj checkobj = new CheckEligibility_Obj(driver);
	Retailflow_Obj retailobj = new Retailflow_Obj(driver);

	@Given("Launch the dhanlapp webapplication")
	public void launch_the_dhanlap_webapplication() {
		driver = BaseClass.getDriver();
		driver.get(ConfigReader.getProperty("url"));
	}

	@And("click the Check Eligibility link")
	public void click_the_check_eligibility_link() throws Throwable {
		for (int i = 0; i < 200; i++) {
			try {
				checkobj.Check_Eligibility().click();
				break;
			} catch (Exception e) {
				if (i == 199) {
					Assert.fail(e.getMessage());
				}
			}
		}

	}

	@And("Enter the valid Mobile Number")
	public void enter_the_valid_mobile_number() {
		waithelper.waitForElementwithFluentwait(driver, checkobj.mob_numer());
		checkobj.mob_numer().sendKeys("9677610621");
	}

	@And("Enter the Valid Pan Number")
	public void enter_the_valid_pan_number() {
		waithelper.waitForElementwithFluentwait(driver, checkobj.pan_no());
		checkobj.pan_no().sendKeys("DXFPA7235C");
	}

	@And("Click the GetOtp button")
	public void click_the_get_otp_button() throws Throwable {
		waithelper.waitForElementwithFluentwait(driver, checkobj.Get_otp());
		checkobj.Get_otp().click();

	}

	@And("Enter the six digit otp")
	public void enter_the_six_digit_otp() throws Throwable {
//		waithelper.waitForElementwithFluentwait(driver, checkobj.enter_otp());
//		javascripthelper.scrollToElement(checkobj.enter_otp());
		//checkobj.enter_otp().sendKeys("123456");
		waithelper.waitForOTP(By.id("otp2"), null);
		System.out.println("The MFcenral OTP Entered Successfully!");
	}

	@And("User click submit btn")
	public void User_click_submit_btn() throws Throwable {
		waithelper.waitForElementwithFluentwait(driver, checkobj.Submit_otp());
		checkobj.Submit_otp().click();
	}

	@And("User Enter Kfintech Otp and submit")
	public void user_enter_kfintech_otp_and_submit() throws Throwable {
		waithelper.waitForElementwithFluentwait(driver, checkobj.kfintech_text());
		Assert.assertTrue(checkobj.kfintech_text().isDisplayed(), "Enter OTP received from KFintech");
//		waithelper.waitForElementwithFluentwait(driver, checkobj.kfintech_otp());
//		checkobj.kfintech_otp().sendKeys("987654");
		waithelper.waitForOTP(By.name("kfintech_otp"), null);
		System.out.println("The KFintech OTP Entered Successfully!");
		waithelper.waitForElementwithFluentwait(driver, checkobj.Kfin_submit_otp());
		checkobj.Kfin_submit_otp().click();
	}

	@And("User can see the Check Eligibility Homepage")
	public void user_can_see_the_check_eligibility_homepage() throws Throwable {
		waithelper.waitForElementwithFluentwait(driver, checkobj.congrats());
		checkobj.congrats().isDisplayed();
		waithelper.waitForElementwithFluentwait(driver, checkobj.checkEli_Username());
		String Username = checkobj.checkEli_Username().getText();
		System.out.println("UserName = " + Username);
	}

	@And("user click Get Details button")
	public void user_click_get_details_button() {
		waithelper.waitForElementwithFluentwait(driver, checkobj.Get_Details());
		checkobj.Get_Details().click();
	}

	@And("user verify the name of the customer dashboard")
	public void user_verify_the_name_of_the_customer_dashboard() {
		waithelper.waitForElementwithFluentwait(driver, retailobj.Welcome_name());
		String dashboardName = retailobj.Welcome_name().getText();
		System.out.println("Verified customer dashboard name: " + dashboardName);
	}

	@And("user click continue loan")
	public void user_click_continue_loan() {
		waithelper.waitForElementwithFluentwait(driver, retailobj.Continue_loan());
		retailobj.Continue_loan().click();
	}

	@And("user can see the combo screen")
	public void user_can_see_the_combo_screen() {

		waithelper.waitForElementwithFluentwait(driver, retailobj.Eligible_loan_amount());
		retailobj.Eligible_loan_amount().isDisplayed();
		waithelper.waitForElementwithFluentwait(driver, retailobj.loan_amount());
		String loanamt = retailobj.loan_amount().getText();
		System.out.println("Combo screen displayed successfully.");
		System.out.println("The Eligible loan amount is = " +loanamt);
	}

}
