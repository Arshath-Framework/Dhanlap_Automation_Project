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

public class ExistingCheckEligibility extends BaseClass {

	WebDriver driver = BaseClass.getDriver();
	WaitHelper waithelper = new WaitHelper(driver);
	JavascriptHelper javascripthelper = new JavascriptHelper(driver);
	CheckEligibility_Obj checkobj = new CheckEligibility_Obj(driver);
	Retailflow_Obj retailobj = new Retailflow_Obj(driver);
	
	
	@And("verify is a existing user")
	public void verify_is_a_existing_user() throws Throwable {
		waithelper.waitForElementwithFluentwait(driver, checkobj.Existing_AF());
		Assert.assertEquals(checkobj.Existing_AF().getText(), "Existing Application Found");
		
		waithelper.waitForElementwithFluentwait(driver, checkobj.EAF_Text());
		String msg = checkobj.EAF_Text().getText();
		System.out.println("The Message is :" +msg);
		
	}
	
	@And("user click go to dashboard")
	public void user_click_go_to_dashboard() throws Throwable {
		waithelper.waitForElementwithFluentwait(driver, checkobj.GoTo_Dashboard());
		checkobj.GoTo_Dashboard().click();
	}
	
	@And("User Enter cas Otp and submit")
	public void user_enter_cas_otp_and_submit() throws Throwable {
		waithelper.waitForElementwithFluentwait(driver, retailobj.Let_us_verify_your_CAS());		
		Assert.assertEquals(retailobj.Let_us_verify_your_CAS().getText(), "Let us verify your CAS");
		
		
//		waithelper.waitForElementwithFluentwait(driver, retailobj.cas_otp());
//		retailobj.cas_otp().sendKeys("987654");
		waithelper.waitForOTP(By.id("otp"), null);
		System.out.println("The CAS OTP Entered Successfully!");
		
		waithelper.waitForElementwithFluentwait(driver, retailobj.cas_submit());
		retailobj.cas_submit().click();

	}
	
	
	
	
	}

