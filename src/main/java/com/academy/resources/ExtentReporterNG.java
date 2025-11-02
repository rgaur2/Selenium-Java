package com.academy.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	
	
	public static ExtentReports getReportObject()
	{
		ExtentReports extent ;
		
		
		String path = System.getProperty("user.dir")+"\\reports\\index.html"; // will create a new Folder with name of reports and file name of report is index.html
		
		//child class 	ExtentSparkReporter 
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results");
		
		//parent class ExtentReports
		// add child class refernce in parent class
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Rahul Shetty");
		return extent;
	}

}
