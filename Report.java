package com.jUnitPractice.testjUnit;
 
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
 
public class Report {
 
    private static ExtentReports extent;
 
    public static ExtentReports getReportObject() {
        if (extent == null) {
            // Define a valid path for the report file
        	String path = System.getProperty("user.dir") + "/target/flipkart_automation_report.html";
 
 
            ExtentSparkReporter reporter = new ExtentSparkReporter(path);
            reporter.config().setReportName("Flipkart Automation Report");
            reporter.config().setDocumentTitle("Test Results");
 
            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Tester", "Mukesh");
        }
 
        return extent;
    }
}