package com.jUnitPractice.testjUnit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class JUnitDemo {
	
	WebDriver driver;
	@BeforeEach
	  public void launchBroswer()
	  {
		  System.setProperty("webdriver.chrome.driver","C:\\Users\\inturi.dhineesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	      driver = new ChromeDriver();
	      driver.manage().window().maximize();
	  }
	  
	@Test
	  public void testcase1(WebDriver driver)
	  {
			driver.get("https://www.saucedemo.com/");
			driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
			  driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
			  driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
			  System.out.println("successfulu logined");
			  driver.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-backpack\"]")).click();
	  }
	
	@AfterEach
	public void closeBrouser(WebDriver driver) {
		driver.close();
	}

}
