package org.runner;

import org.helper.JVMReportCreation;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src\\test\\resources\\FeatureFiles", glue = "org.steps", 
dryRun = false, monochrome = true,
plugin = {"html:C:\\Users\\imsan\\eclipse-workspace\\CucumberIpt\\Reports\\HtmlReport",
		   "json:C:\\Users\\imsan\\eclipse-workspace\\CucumberIpt\\Reports\\JsonReport\\fb.json",
		   "junit:C:\\Users\\imsan\\eclipse-workspace\\CucumberIpt\\Reports\\JunitReport\\fbk.xml",
		   "rerun:C:\\Users\\imsan\\eclipse-workspace\\CucumberIpt\\AllfailedScenerios\\failedScenerio.txt"})
public class Runner {

	@AfterClass
	public static void afterAllScenarios() {
		JVMReportCreation.generateJvmReport("C:\\Users\\imsan\\eclipse-workspace\\CucumberIpt\\Reports\\JsonReport\\fb.json");

	}
}
