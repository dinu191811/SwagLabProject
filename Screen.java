package com.jUnitPractice.testjUnit;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Screen {

	public static ExtentReports getReportObject() {
        ExtentSparkReporter spark = new ExtentSparkReporter("C:\\Java\\login\\ExtentReport.html");
        spark.config().setReportName("SauceDemo Login Report");
        spark.config().setDocumentTitle("Test Results");

        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Tester", "Inturi Dhineesh");
        return extent;
    }
		
}


