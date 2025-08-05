package com.jUnitPractice.testjUnit;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class BrowserSwitching {
	WebDriver driver;
	@Parameters("browser")
	 
	@BeforeClass
	public void setup(String browser) {
		Scanner sc=new Scanner(System.in);
		System.out.println("chrome or edge");
		String str=sc.nextLine();
	 
	if (browser.equalsIgnoreCase("chrome")) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\inturi.dhineesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver=new ChromeDriver(); 
	} 
	else if (browser.equalsIgnoreCase("edge")) {
		System.setProperty("webdriver.edge.driver","C:\\Users\\inturi.dhineesh\\Downloads\\edgedriver_win64\\chromedriver-win64\\msedgedriver.exe");
		driver = new EdgeDriver();
	} 
	else {
	 throw new IllegalArgumentException("Browser not supported");
	 }
	 
	driver.manage().window().maximize();
	 
	}
	 
	@Test
	public void openApp() {
	driver.get("https://www.saucedemo.com/");
	System.out.println("Title: " + driver.getTitle()); 
	}
	 
	@AfterClass
	public void tearDown() {
	 driver.quit();
	}
}
