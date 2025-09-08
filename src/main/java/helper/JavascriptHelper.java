package helper;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavascriptHelper {
	private WebDriver driver;
	
	
	public JavascriptHelper(WebDriver driver) {
		this.driver= driver;
	}
	
	public Object executeScript(String script) {
		JavascriptExecutor exe = (JavascriptExecutor) driver;
		return exe.executeScript(script);
	}
	
	public Object executeScript(String script, Object... args) {
		JavascriptExecutor exe = (JavascriptExecutor) driver;
		return exe.executeScript(script, args);
	}
	
	
	//click to the Element
	public void JSEClick(WebElement Element) {
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", Element);
	}
	
	//scrollToElement
	public void scrollToElement(WebElement element) {
		executeScript("window.scrollTo(arguments[0],arguments[1])", element.getLocation().x, element.getLocation().y);
	}
	
	//scrollToElementAndClick
	public void scrollToElementAndClick(WebElement element) {
		scrollToElement(element);
		element.click();
	}
	
	//scrollIntoView
	public void scrollIntoView(WebElement element) {
		executeScript("arguments[0].scrollIntoView()", element);
	}
	
	
	
	
	
	
	

}
