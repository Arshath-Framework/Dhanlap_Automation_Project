package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import base.BaseClass;
import helper.JavascriptHelper;
import helper.WaitHelper;
import pages.CheckEligibility_Obj;
import pages.Retailflow_Obj;

public class Newuser_Retailflow extends BaseClass{

	
	WebDriver driver = BaseClass.getDriver();
	WaitHelper waithelper = new WaitHelper(driver);
	JavascriptHelper javascripthelper = new JavascriptHelper(driver);
	CheckEligibility_Obj checkobj = new CheckEligibility_Obj(driver);
	Retailflow_Obj retailobj = new Retailflow_Obj(driver);
	
	
	
	
}
