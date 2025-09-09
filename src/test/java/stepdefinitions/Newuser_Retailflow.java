package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import base.BaseClass;
import helper.JavascriptHelper;
import helper.WaitHelper;
import io.cucumber.java.en.And;
import pages.CheckEligibility_Obj;
import pages.Retailflow_Obj;

public class Newuser_Retailflow extends BaseClass {

	WebDriver driver = BaseClass.getDriver();
	WaitHelper waithelper = new WaitHelper(driver);
	JavascriptHelper javascripthelper = new JavascriptHelper(driver);
	CheckEligibility_Obj checkobj = new CheckEligibility_Obj(driver);
	Retailflow_Obj retailobj = new Retailflow_Obj(driver);

	@And("click Getloan button in homepage")
	public void click_getloan_button_in_homepage() {
		
		for (int i = 0; i < 200; i++) {
			try {
				retailobj.Get_loan().click();
				break;
			} catch (Exception e) {
				if (i == 199) {
					Assert.fail(e.getMessage());
				}
			}
		}

	}

	@And("Enter the valid Sign up Mobile Number")
	public void enter_the_valid_sign_up_mobile_number() {
		waithelper.waitForElementwithFluentwait(driver, checkobj.mob_numer());
		checkobj.mob_numer().sendKeys("9677610621");
	}

	@And("tick the checkbox agree to ark neo finance")
	public void tick_the_checkbox_agree_to_ark_neo_finance() {
		waithelper.waitForElementwithFluentwait(driver, retailobj.signup_checkbox());
		retailobj.signup_checkbox().click();
	}
	
	@And("Enter the six digit mobile sign up otp")
	public void enter_the_six_digit_mobile_sign_up_otp()throws Throwable {
		  waithelper.waitForElementwithFluentwait(driver, retailobj.verify_otp_text());
		  retailobj.verify_otp_text().isDisplayed();
		  
		  waithelper.waitForOTP(By.id("mobile_otp"), By.id("resendButton"));
		  System.out.println("Mobile OTP Entered successfully!");
			  
	}

	@And("Enter the valid Sign up email id")
	public void enter_the_valid_sign_up_email_id() {
		waithelper.waitForElementwithFluentwait(driver, retailobj.signup_email());
		retailobj.signup_email().sendKeys("arshathabcv@gmail.com");
	}

	@And("Enter the six digit email otp")
	public void enter_the_six_digit_email_otp() {
waithelper.waitForOTP(By.id("email_otp"), By.id("resendButton"));
System.out.println("Email OTP Entered successfully!");
	}

	@And("click the lamf check Eligibility button")
	public void click_the_lamf_check_eligibility_button() {
		waithelper.waitForElementwithFluentwait(driver, retailobj.lamf_checkeligibility());
		retailobj.lamf_checkeligibility().click();
	}

	@And("click the Get started button in welcome page")
	public void click_the_get_started_button_in_welcome_page() {
		waithelper.waitForElementwithFluentwait(driver, retailobj.lamf_getstarted());
		retailobj.lamf_getstarted().click();
	}

	@And("Enter the valid personal details")
	public void enter_the_valid_personal_details() {
		waithelper.waitForElementwithFluentwait(driver, retailobj.lamf_panno());
		retailobj.lamf_panno().click();
		waithelper.waitForElementwithFluentwait(driver, retailobj.lamf_panno1());
		retailobj.lamf_panno1().sendKeys("DXFPA7235C");
		
		waithelper.waitForElementwithFluentwait(driver, retailobj.lamf_date());
		retailobj.lamf_date().click();
		retailobj.lamf_date().sendKeys("01");
		
		waithelper.waitForElementwithFluentwait(driver, retailobj.lamf_month());
		retailobj.lamf_month().click();
		retailobj.lamf_month().sendKeys("10");
		
		waithelper.waitForElementwithFluentwait(driver, retailobj.lamf_year());
		retailobj.lamf_year().click();
		retailobj.lamf_year().sendKeys("1998");
		
		waithelper.waitForElementwithFluentwait(driver, retailobj.lamf_checkbox());
		retailobj.lamf_checkbox().click();
		
		
	}

	@And("click the proceed button in homepage")
	public void click_the_proceed_button_in_homepage() {
		waithelper.waitForElementwithFluentwait(driver, retailobj.lamf_proceed());
		retailobj.lamf_proceed().click();
	}

	@And("verify the check loan Eligibility page")
	public void verify_the_check_loan_eligibility_page() {
		waithelper.waitForElementwithFluentwait(driver, retailobj.PAN_Number());
		String panno = retailobj.PAN_Number().getText();
		System.out.println("The PAN No Is :" + panno);

		waithelper.waitForElementwithFluentwait(driver, retailobj.Mobile_Number());
		String mobno = retailobj.Mobile_Number().getAttribute("value");
		System.out.println("The Mob No Is :" + mobno);

		waithelper.waitForElementwithFluentwait(driver, retailobj.E_mail());
		String email = retailobj.E_mail().getAttribute("value");
		System.out.println("The Email Id Is :" + email);

	}

	@And("click the get my portfolio button")
	public void click_the_get_my_portfolio_button() {
		waithelper.waitForElementwithFluentwait(driver, retailobj.Get_My_Portfolio());
		retailobj.Get_My_Portfolio().click();		

	}

	@And("Enter the valid MFcentral otp and click next")
	public void enter_the_valid_m_fcentral_otp_and_click_next() {
		waithelper.waitForOTP(By.name("otp"), null);
		System.out.println("MFcentral OTP Entered successfully!");
		waithelper.waitForElementwithFluentwait(driver, retailobj.mfcentral_next());
		retailobj.mfcentral_next().click();
	}

	@And("Enter the valid Kfintech otp and click verify Otp")
	public void enter_the_valid_kfintech_otp_and_click_verify_otp() {
		waithelper.waitForOTP(By.name("kfintech_otp"), null);
		System.out.println("KFintech OTP Entered successfully!");
		waithelper.waitForElementwithFluentwait(driver, retailobj.lamf_Verify_otp());
		retailobj.lamf_Verify_otp().click();
	}

}
