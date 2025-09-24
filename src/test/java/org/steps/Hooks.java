package org.steps;

import org.helper.BaseClass;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseClass {

	@Before
	public void beforeclass() {
		 browserLaunch();
	}
	@After
	public void afterclass() {
		 closeBrowser();

	}
}
