package stepDefinationTest;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

import pageObject.LoginPageClass;

public class LogInTest {

	public static WebDriver driver;
	public LoginPageClass lg;
	@Given("User launch the chrome browser")
	public void user_launch_the_chrome_browser() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	}

	@When("user navigate to the url {string}")
	public void user_navigate_to_the_url(String url) {
		driver.get(url);
	}

	@When("User enter the valid username {string}")
	public void user_enter_the_valid_username(String userName) {
		lg = new LoginPageClass(driver);
		lg.enterUserName(userName);
	}

	@When("User enter the valid password {string}")
	public void user_enter_the_valid_password(String password) {
		lg.enterPassword(password);
	}

	@When("User click on login button")
	public void user_click_on_login_button() {
		lg.clickOnLoginButton();
	}

	@Then("Page title should be {string}")
	public void page_title_should_be(String pageTitle) {
		Assert.assertEquals(pageTitle, lg.PageTitle());
	}

	@Then("User click on menu button")
	public void user_click_on_menu_button() {
		lg.clickOnMenuButton();
	}

	@Then("User click on logout button")
	public void user_click_on_logout_button() {
		lg.clickOnLogOutButton();
	}

	@Then("User close the browser")
	public void user_close_the_browser() {
		driver.close();
	}

}
