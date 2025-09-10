package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Retailflow_Obj {

	// initialize driver , web elements
	public Retailflow_Obj(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@id='termsCheckbox']")
	private WebElement signup_checkbox;

	public WebElement signup_checkbox() {
		return signup_checkbox;
	}

	@FindBy(xpath = "//input[@id='mobile_otp']")
	private WebElement signup_otp;

	public WebElement signup_otp() {
		return signup_otp;
	}

	@FindBy(xpath = "//input[@id='emailInput']")
	private WebElement signup_email;

	public WebElement signup_email() {
		return signup_email;
	}

	@FindBy(xpath = "//input[@id='email_otp']")
	private WebElement email_otp;

	public WebElement email_otp() {
		return email_otp;
	}

	@FindBy(xpath = "(//a[normalize-space()='Check Eligibility'])[1]")
	private WebElement lamf_checkeligibility;

	public WebElement lamf_checkeligibility() {
		return lamf_checkeligibility;
	}

	@FindBy(xpath = "(//a[@class='inline-flex items-center text-lg justify-center rounded bg-indigo-500 h-12 px-6 font-medium text-white transition duration-200 focus:shadow-outline focus:outline-none'])[1]")
	private WebElement lamf_getstarted;

	public WebElement lamf_getstarted() {
		return lamf_getstarted;
	}

	@FindBy(xpath = "(//div[@id='pan_no_container'])[1]")
	private WebElement lamf_panno;

	public WebElement lamf_panno() {
		return lamf_panno;
	}
	
	@FindBy(xpath = "//input[@id='pan_no']")
	private WebElement lamf_panno1;

	public WebElement lamf_panno1() {
		return lamf_panno1;
	}

	@FindBy(xpath = "//select[@id='day']")
	private WebElement lamf_date;

	public WebElement lamf_date() {
		return lamf_date;
	}

	@FindBy(xpath = "//select[@id='month']")
	private WebElement lamf_month;

	public WebElement lamf_month() {
		return lamf_month;
	}

	@FindBy(xpath = "//select[@id='year']")
	private WebElement lamf_year;

	public WebElement lamf_year() {
		return lamf_year;
	}

	// input[@id='checkbox_2']
	@FindBy(xpath = "//input[@id='checkbox_2']")
	private WebElement lamf_checkbox;

	public WebElement lamf_checkbox() {
		return lamf_checkbox;
	}

	@FindBy(xpath = "//button[@id='submit_button']")
	private WebElement lamf_proceed;

	public WebElement lamf_proceed() {
		return lamf_proceed;
	}

	@FindBy(xpath = "(//a[@title='Get Loan'][normalize-space()='Get Loan'])[1]")
	private WebElement Get_loan;

	public WebElement Get_loan() {
		return Get_loan;
	}

	@FindBy(xpath = "(//a[contains(text(), 'Sign in')])[1]")
	private WebElement Sign_in;

	public WebElement Sign_in() {
		return Sign_in;
	}

	@FindBy(xpath = "//div[.='Enter your Email/Mobile Number']")
	private WebElement signin_verification;

	public WebElement siginverification() {
		return signin_verification;
	}

	@FindBy(xpath = "//input[@id='mobile']")
	private WebElement mob_No;

	public WebElement mob_No() {
		return mob_No;
	}

	@FindBy(xpath = "//button[@id='verifyButton']")
	private WebElement send_otp;

	public WebElement send_otp() {
		return send_otp;
	}

	@FindBy(xpath = "//div[@class='sm:px-8 text-neutral-900 text-xl font-semibold']")
	private WebElement verify_otp_text;

	public WebElement verify_otp_text() {
		return verify_otp_text;
	}

	@FindBy(xpath = "//input[@id='mobile_or_email_otp']")
	private WebElement Enter_otp;

	public WebElement Enter_otp() {
		return Enter_otp;
	}

	@FindBy(xpath = "//button[@id='verifyButton']")
	private WebElement verify_otp;

	public WebElement verify_otp() {
		return verify_otp;
	}

	@FindBy(xpath = "(//div[@id='resendButton'])[1]")
	private WebElement Resend_otp;

	public WebElement Resend_otp() {
		return Resend_otp;
	}

	@FindBy(xpath = "//a[contains(text(),'Dashboard')]")
	private WebElement Dashboard_button;

	public WebElement Dashboard_button() {
		return Dashboard_button;
	}

	@FindBy(xpath = "//button[contains(text(),'Logout')]")
	private WebElement Logout_button;

	public WebElement Logout_button() {
		return Logout_button;
	}

	@FindBy(xpath = "//div[contains(text(),'Welcome')]/span[@class='text-indigo-500']")
	private WebElement Welcome_name;

	public WebElement Welcome_name() {
		return Welcome_name;
	}

	@FindBy(xpath = "(//a[contains(text(),'Continue loan')])[1]")
	private WebElement Continue_loan;

	public WebElement Continue_loan() {
		return Continue_loan;
	}

	@FindBy(xpath = "//div[@class='ml-5 pt-4.5 pb-3 text-emerald-500']")
	private WebElement PAN_Number;

	public WebElement PAN_Number() {
		return PAN_Number;
	}
	
	
	@FindBy(xpath = "//input[@id='core_user_mobile']")
	private WebElement Mobile_Number;

	public WebElement Mobile_Number() {
		return Mobile_Number;
	}
	
	@FindBy(xpath = "//input[@id='core_user_email']")
	private WebElement E_mail;

	public WebElement E_mail() {
		return E_mail;
	}

	@FindBy(xpath = "//button[@id='verifyButton']//span[@id='otp_button_text']")
	private WebElement Get_My_Portfolio;

	public WebElement Get_My_Portfolio() {
		return Get_My_Portfolio;
	}

	@FindBy(xpath = "(//input[@name='otp'])[1]")
	private WebElement mfcentral_otp;

	public WebElement mfcentral_otp() {
		return mfcentral_otp;
	}

	@FindBy(xpath = "(//button[contains(text(),'Next')])[1]")
	private WebElement mfcentral_next;

	public WebElement mfcentral_next() {
		return mfcentral_next;
	}

	@FindBy(xpath = "//input[@name='kfintech_otp']")
	private WebElement kfintech_otp;

	public WebElement kfintech_otp() {
		return kfintech_otp;
	}

	@FindBy(xpath = "//button[contains(text(),'Verify OTP')]")
	private WebElement lamf_Verify_otp;

	public WebElement lamf_Verify_otp() {
		return lamf_Verify_otp;
	}
	@FindBy(xpath = "//div[contains(text(), 'Let us verify your CAS')]")
	private WebElement Let_us_verify_your_CAS;

	public WebElement Let_us_verify_your_CAS() {
		return Let_us_verify_your_CAS;
	}

	@FindBy(xpath = "//input[@id='otp']")
	private WebElement cas_otp;

	public WebElement cas_otp() {
		return cas_otp;
	}
	
	@FindBy(xpath = "//button[normalize-space()='Submit']")
	private WebElement cas_submit;

	public WebElement cas_submit() {
		return cas_submit;
	}
	
	@FindBy(xpath = "(//span[@id=\"confirm\"])[1]")
	private WebElement lamf_discard;

	public WebElement lamf_discard() {
		return lamf_discard;
	}

	@FindBy(xpath = "//div/input[@id='OtherReason_LAMF']")
	private WebElement discard_otherreason;

	public WebElement discard_otherreason() {
		return discard_otherreason;
	}

	@FindBy(xpath = "(//button[contains(text(),'Discard and start a new loan')])[1]")
	private WebElement discard_startnewloan;

	public WebElement discard_startnewloan() {
		return discard_startnewloan;
	}

	@FindBy(xpath = "//div[@class=\"mt-4 modal-close-LAMF text-center pt-3.5 pb-3 cursor-pointer bg-indigo-500 text-white rounded-xl text-sm\"]")
	private WebElement discard_cancel;

	public WebElement discard_cancel() {
		return discard_cancel;
	}

	
	//************************Combo Screen************************//
	
	@FindBy(xpath = "//div[contains(text(),'Eligible loan amount')]")
	private WebElement Eligible_loan_amount;

	public WebElement Eligible_loan_amount() {
		return Eligible_loan_amount;
	}

	@FindBy(xpath = "//div[@class='css-text-146c3p1 text-neutral-900 text-xl font-semibold']")
	private WebElement loan_amount;

	public WebElement loan_amount() {
		return loan_amount;
	}

	@FindBy(xpath = "//div[@class='css-text-146c3p1']//*[name()='svg']")
	private WebElement loan_edit;

	public WebElement loan_edit() {
		return loan_edit;
	}

	@FindBy(xpath = "//input[@inputmode='numeric']")
	private WebElement loan_amount_enter;

	public WebElement loan_amount_enter() {
		return loan_amount_enter;
	}

	@FindBy(xpath = "//div[@class='css-view-175oi2r flex-row justify-between mt-3']/div[1]")
	private WebElement loan_amount_cancel;

	public WebElement loan_amount_cancel() {
		return loan_amount_cancel;
	}

	@FindBy(xpath = "//div[@class='css-view-175oi2r flex-row justify-between mt-3']/div[2]")
	private WebElement loan_amount_confirm;

	public WebElement loan_amount_confirm() {
		return loan_amount_confirm;
	}
	
	@FindBy(xpath = "//div[contains(text(),'Interest Only')]")
	private WebElement loan_Interest_only;

	public WebElement loan_Interest_only() {
		return loan_Interest_only;
	}
	
	@FindBy(xpath = "(//div[@class='css-view-175oi2r r-cursor-1loqt21 r-touchAction-1otgn73 flex-1 py-2 rounded-lg ml-1 bg-white'])[1]")
	private WebElement loan_EMI;

	public WebElement loan_EMI() {
		return loan_EMI;
	}	
	
	@FindBy(xpath = "(//div[@class='css-text-146c3p1 pt-2 pb-1.5 px-4 text-center text-white font-normal text-xs uppercase'])[1]")
	private WebElement loan_Lowest_Interest_only;

	public WebElement loan_Lowest_Interest_only() {
		return loan_Lowest_Interest_only;
	}	
			
	
}
