package com.jUnitPractice.testjUnit;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestingPractice2 {
	
	WebDriver driver;
	@BeforeSuite()
	public void start() {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\inturi.dhineesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	      driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@Test()

	public void testing1() throws InterruptedException {
		
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce1");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase1");
		
	}
	
	@Test(dependsOnMethods= {"testing1"})
	public void testing2() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce@");
		
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase2");
		Thread.sleep(2000);
	}
	@Test(dependsOnMethods= {"testing2"})
	public void testing3() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard@user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase3");
		Thread.sleep(2000);
	}
	@Test(dependsOnMethods= {"testing3"})
	public void testing4() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("sauce");
		
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase4");
		Thread.sleep(2000);
	}
//	@Test
//	
//	public void testing5(ExpectedConditions=ArithmeticExeption.class) {
//		
//	}
	
	@Test()
	@Parameters({"username","password"})
	public void testing11(String username,String password) throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys(username);
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
		
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("username"+username);
		System.out.println("password"+password);
		Thread.sleep(2000);
	}
	
	
	
}
