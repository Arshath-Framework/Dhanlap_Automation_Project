package stepdefinitions;

import base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginSteps {
    WebDriver driver;
    LoginPage loginPage;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        driver = BaseClass.getDriver();
        loginPage = new LoginPage(driver);
        driver.get(ConfigReader.getProperty("url"));
    }

    @When("user enters valid username and password")
    public void enter_credentials() {
        loginPage.enterUsername("admin");
        loginPage.enterPassword("pass");
        loginPage.clickLogin();
    }

    @Then("user should be redirected to dashboard")
    public void verify_login_success() {
        try {
            Assert.assertTrue(loginPage.isLoggedIn());
        } catch (AssertionError e) {
            BaseClass.takeScreenshot("login_failure");
            throw e;
        }
    }

    @After
    public void tearDown() {
        BaseClass.quitDriver();
    }
}
