package helper;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseClass;

public class WaitHelper {
	private WebDriver driver;
	String fileLocation = System.getProperty("user.dir") + "\\configs\\data.properties";
	FileInputStream fileInputStream;

	// waithelper constrcutor
	public WaitHelper(WebDriver driver) {
		this.driver = driver;
	}

	// set Implicitwait
	public void setImplicitwait(long timeout) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
	}

	// set explicit wait
	@SuppressWarnings("unused")
	private WebDriverWait getwait(int timeOutInSeconds, int pollingEveryInMilisec) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSeconds));
		wait.ignoring(NoSuchElementException.class);
		wait.ignoring(ElementNotInteractableException.class);
		wait.ignoring(StaleElementReferenceException.class);
		wait.ignoring(NoSuchFrameException.class);
		return wait;

	}

	// Wait for an element with FluentWait
	public WebElement waitForElementwithFluentwait(WebDriver driver, WebElement element) {
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(60))
				.pollingEvery(Duration.ofMillis(200)).ignoring(Exception.class);

		WebElement element1 = wait.until(ExpectedConditions.visibilityOf(element));
		return element1;
	}

	// Wait for an element with OTPwait
	public static void waitforOTP(WebDriver driver, By otpInputLocator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60)); // wait up to 60 seconds

		wait.until((ExpectedCondition<Boolean>) wd -> {
			WebElement otpField = wd.findElement(otpInputLocator);
			String enteredText = otpField.getAttribute("value");
			return enteredText != null && enteredText.matches("\\d{6}"); // checks for exactly 6 digits
		});

		System.out.println("OTP entered successfully!");
	}

	public static void main(String[] args) {
		WebDriver driver = BaseClass.getDriver();

		// Example: Wait for OTP input field to contain 6 digits
		By otpInput = By.id("otpInput"); // Change to your actual locator
		waitforOTP(driver, otpInput);
	}

	public void waitForOTP(By otpInputLocator, By resendBtnLocator) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(driver -> {
				WebElement otpField = driver.findElement(otpInputLocator);
				String enteredText = otpField.getAttribute("value");
				return enteredText != null && enteredText.matches("\\d{6}");
			});
			System.out.println("✅ OTP Entered Successfully!");
			
		} catch (Exception e) {
			System.out.println("⚠️ OTP not entered in 60 seconds. Checking for Resend button...");
			try {
				WebElement resendBtn = driver.findElement(resendBtnLocator);
				if (resendBtn.isDisplayed() && resendBtn.isEnabled()) {
					System.out.println("🔄 Resend OTP button is enabled.");
				} else {
					System.out.println("❌ Resend OTP button not available.");
				}
			} catch (Exception ex) {
				System.out.println("❌ Could not find Resend OTP button.");
			}
		}
	}

}
