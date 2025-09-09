package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.BaseClass;
import helper.JavascriptHelper;
import helper.WaitHelper;
import io.cucumber.java.en.And;
import pages.CheckEligibility_Obj;
import pages.Retailflow_Obj;

public class Retailflow extends BaseClass{

	WebDriver driver = BaseClass.getDriver();
	WaitHelper waithelper = new WaitHelper(driver);
	JavascriptHelper javascripthelper = new JavascriptHelper(driver);
	CheckEligibility_Obj checkobj = new CheckEligibility_Obj(driver);
	Retailflow_Obj retailobj = new Retailflow_Obj(driver);
	
	
	@And("click sigin button in homepage")
	public void click_sigin_button_in_homepage() throws Throwable{
	  waithelper.waitForElementwithFluentwait(driver, retailobj.Sign_in());
	  retailobj.Sign_in().click();
	  waithelper.waitForElementwithFluentwait(driver, retailobj.siginverification());
	  retailobj.siginverification().isDisplayed();
	}

	@And("Enter the valid Sign in Mobile Number")
	public void enter_the_valid_sign_in_mobile_number() throws Throwable{
		  waithelper.waitForElementwithFluentwait(driver, retailobj.mob_No());
		  retailobj.mob_No().sendKeys("9677610621");
	}
	
	@And("Click the sendotp button")
	public void click_the_sendotp_button() throws Throwable{
		  waithelper.waitForElementwithFluentwait(driver, retailobj.send_otp());
		  retailobj.send_otp().click();
	}

	@And("Enter the six digit mobile otp")
	public void enter_the_six_digit_mobile_otp()throws Throwable {
		  waithelper.waitForElementwithFluentwait(driver, retailobj.verify_otp_text());
		  retailobj.verify_otp_text().isDisplayed();
		  
		  waithelper.waitForOTP(By.id("mobile_or_email_otp"), By.id("resendButton"));
		  System.out.println("The Mobile OTP Entered Successfully!");
			  
	}

	@And("click the verify button")
	public void click_the_verify_button()throws Throwable {
		  waithelper.waitForElementwithFluentwait(driver, retailobj.verify_otp());
		  retailobj.verify_otp().click();
	}
	
	
	
}
