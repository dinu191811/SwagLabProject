package com.jUnitPractice.testjUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;


	
public class IgnoreAndEnable {
	
	WebDriver driver;
	@BeforeSuite(groups= {"smoke"})
	public void start() {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\inturi.dhineesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	      driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@Test(groups= "smoke")
	public void testing1() throws InterruptedException {
		
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce1");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase1");
		
	}
	
	@Test(groups= {"smoke","sanity"})
	public void testing2() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce@");
		
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase2");
		//Thread.sleep(3000);
	}
	@Test(groups= {"smoke","sanity","regression"})
	public void testing3() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard@user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase3");
		//Thread.sleep(3000);
	}
	@Test(groups= {"functional"})
	public void testing4() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("sauce");
		
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase4");
		//Thread.sleep(3000);
	}
	@Test()
	public void testing5() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("Standard@user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase5");
		//Thread.sleep(3000);
	}
	
	@Test(priority=6)
	public void testing6() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("STANDAR_USER");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase6");
		//Thread.sleep(3000);
	}
	@Test(priority=7)
	public void testing7() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standarduser");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase7");
		//Thread.sleep(3000);
	}
	@Test(priority=8)
	public void testing8() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_User");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase8");
		//Thread.sleep(3000);
	}
	@Test(priority=9)
	public void testing9() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("Standard_User");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase9");
		//Thread.sleep(3000);
	}
	@Test(priority=10)
	public void testing10() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("error_User");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase10");
		//Thread.sleep(3000);
	}
	@Test(priority=11)
	public void testing11() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase11");
		//Thread.sleep(3000);
	}
	
	@AfterTest
	public void aftertest() {
		driver.close();
	}
}


