package helper;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;

public class AlertHelper {
	private  WebDriver driver;
	
	public AlertHelper(WebDriver driver) {
		this.driver = driver;
		
	}

	//switch to alert
	public Alert getAlert() {
		return driver.switchTo().alert();
	}
	
	
	//accept the alert
	public void AcceptAlert() {
		getAlert().accept();
	}
	
	//dismiss the alert
	public void DismissAlert() {
		getAlert().dismiss();
	}
	
	
	
	
	
	
}
