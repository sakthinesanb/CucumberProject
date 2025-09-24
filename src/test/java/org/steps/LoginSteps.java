package org.steps;

import org.helper.BaseClass;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps extends BaseClass {
	public static WebDriver driver;

	@Given("User have to open facbook url")
	public void user_have_to_open_facbook_url() {
		driver = new ChromeDriver();
		BaseClass.driver = driver;
		driver.get("https://www.facebook.com/");
	}
	
	@Then("User have to close the browser")
	public void user_have_to_close_the_browser() {
		driver.quit();
	}

	@Given("User have to maximize the window")
	public void user_have_to_maximize_the_window() {
		driver.manage().window().maximize();
	}

	@When("User have to enter {string} and {string}")
	public void user_have_to_enter_and(String s, String s2) {
		driver.findElement(By.name("email")).sendKeys(s);
		driver.findElement(By.name("pass")).sendKeys(s2);
	}

	@When("User have to click the login button")
	public void user_have_to_click_the_login_button() throws InterruptedException {
		driver.findElement(By.name("login")).click();
	}

	@Then("User have to be in the incorrect password page")
	public void user_have_to_be_in_the_incorrect_password_page() {
		String url = driver.getCurrentUrl();
		if (url.contains("privacy_mutation_token")) {
			System.out.println("Password incorrect page");
		} else {
			System.out.println("not in Password incorrect page");
		}
	}

}
