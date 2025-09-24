package org.steps;

import java.util.List;
import java.util.Map;

import org.helper.BaseClass;
import org.openqa.selenium.By;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ForgetPasswordSteps extends BaseClass {
	@When("User have to click forget password link")
	public void user_have_to_click_forget_password_link() {
		driver.findElement(By.xpath("//a[text()='Forgotten password?']"))
				.click();
	}

	// one Dimensional list
	@Then("User have to enter invalid mobile number")
	public void user_have_to_enter_invalid_mobile_number(DataTable d) {

		List<String> l = d.asList();
		String s = l.get(2);
		driver.findElement(By.id("identify_email")).sendKeys(s);
	}
	// Two Dimensional list
	@Then("User have to enter invalid mobile number twodl")
	public void user_have_to_enter_invalid_mobile_number_twodl(DataTable d) {

		List<List<String>> l2 = d.asLists();
		String s2 = l2.get(0).get(0);
		driver.findElement(By.id("identify_email")).sendKeys(s2);
	}
	// one Dimensional map
	@Then("User have to enter invalid mobile number oneDmap")
	public void user_have_to_enter_invalid_mobile_number_oneDmap(DataTable d) {
		Map<String, String> m = d.asMap(String.class, String.class);
		String m1 = m.get("Name");
		driver.findElement(By.id("identify_email")).sendKeys(m1);
	}
	// Two Dimensional map
	@Then("User have to enter invalid mobile number twoDmap")
	public void user_have_to_enter_invalid_mobile_number_twoDmap(DataTable d) {
		List<Map<String, String>> m2 = d.asMaps();
		String m2d = m2.get(1).get("Name");
		driver.findElement(By.id("identify_email")).sendKeys(m2d);
	}

	@Then("User have to be in the forget password page")
	public void user_have_to_be_in_the_forget_password_page() {

		currentUrl();
		if (currentUrl().contains("recover")) {
			System.out.println("user in the forgot password page");
		} else {
			System.out.println("user not in the forgot password page");
		}
	}

}
