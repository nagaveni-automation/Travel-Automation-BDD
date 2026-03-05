package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utilities.DriverFactory;

public class LoginSteps {

WebDriver driver;
LoginPage loginPage;

@Given("User is on login page")
public void user_is_on_login_page() {

driver = DriverFactory.getDriver();
driver.get("https://gmail.com");

loginPage = new LoginPage(driver);

}

@When("User enters username and password")
public void user_enters_username_and_password() {

loginPage.enterUsername("testuser");
loginPage.enterPassword("test123");
loginPage.clickLogin();

}

@Then("User should login successfully")
public void user_should_login_successfully() {

System.out.println("Login executed successfully");

}

}