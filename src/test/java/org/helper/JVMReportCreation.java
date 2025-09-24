package org.helper;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class JVMReportCreation {

public static void generateJvmReport(String jsonPath) {
		//1. Target location
		File loc=new File("C:\\Users\\imsan\\eclipse-workspace\\CucumberIpt\\Reports\\JvmReport");
		
		//2. Add details
		Configuration con = new Configuration(loc,"FACEBOOK APP");
		con.addClassifications("Sprint", "2.0");
		con.addClassifications("Tested by", "Sakthinesan");
		con.addClassifications("Date", "June 2025");

		//3. Add jsonPath to list
		List<String> l= new ArrayList<>();
		l.add(jsonPath);
		
		//4.Use ReportBuilderClass and call generate report method
		ReportBuilder report=new ReportBuilder(l, con);
		report.generateReports();
	}
}
