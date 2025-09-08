package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckEligibility_Obj {

	// initialize driver , web elements
	public CheckEligibility_Obj(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// below all annotation return web element

	@FindBy(xpath = "(//div[@class='gradient-text font-semibold pt-2 pr-2'])[1]")
	private WebElement Check_Eligibility;

	public WebElement Check_Eligibility() {
		return Check_Eligibility;
	}
	
	@FindBy(xpath = "//input[@id='mobileNumberInput']")
	private WebElement mob_numer;
	public WebElement mob_numer() {
		return mob_numer;
	}

	@FindBy(xpath = "//input[@id='pan_no']")
	private WebElement pan_no;
	public WebElement pan_no() {
		return pan_no;
	}

	@FindBy(xpath = "//button[@id='click_ce_get_otp']")
	private WebElement Get_otp;
	public WebElement Get_otp() {
		return Get_otp;
	}

	@FindBy(xpath = "(//input[@id='otp2'])[1]")
	private WebElement enter_otp;
	public WebElement enter_otp() {
		return enter_otp;
	}

	@FindBy(xpath = "//button[@id='click_ce_submit_otp']")
	private WebElement Submit_otp;
	public WebElement Submit_otp() {
		return Submit_otp;
	}

	// div[@id='incorrectOtpMessage']

	@FindBy(xpath = "//div[contains(text(), 'Enter OTP received from KFintech')]")
	private WebElement kfintech_text;
	public WebElement kfintech_text() {
		return kfintech_text;
	}

	@FindBy(xpath = "//input[@name='kfintech_otp']")
	private WebElement kfintech_otp;
	public WebElement kfintech_otp() {
		return kfintech_otp;
	}

	@FindBy(xpath = "//button[@id='verifyButton']")
	private WebElement Kfin_submit_otp;
	public WebElement Kfin_submit_otp() {
		return Kfin_submit_otp;
	}

	@FindBy(xpath = "//div[@class='pl-6 text-2xl text_2 pt-6 pb-1']")
	private WebElement congrats;
	public WebElement congrats() {		
		return congrats;
	}

	@FindBy(xpath = "//div[@class='pl-6 text-lg text-neutral-900 font-normal']")
	private WebElement checkEli_Username;
	public WebElement checkEli_Username() {
		return checkEli_Username;
	}

	@FindBy(xpath = "//button[contains(text(),'Get Details')]")
	private WebElement Get_Details;
	public WebElement Get_Details() {
		return Get_Details;
	}

	@FindBy(xpath = "//div[contains(text(), 'Existing Application Found')]")
	private WebElement Existing_AF;
	public WebElement Existing_AF() {
		return Existing_AF;
	}

	@FindBy(xpath = "//div[contains(text(), 'Complete or discard your existing loan application to continue')]")
	private WebElement EAF_Text;
	public WebElement EAF_Text() {
		return EAF_Text;
	}

	@FindBy(xpath = "//div[contains(text(), 'Go to Dashboard')]")
	private WebElement GoTo_Dashboard;
	public WebElement GoTo_Dashboard() {
		return GoTo_Dashboard;
	}

	@FindBy(xpath = "//button[contains(text(),'Logout')]")
	private WebElement Logout_button;
	public WebElement Logout_button() {
		return Logout_button;
	}

}
