package com.jUnitPractice.testjUnit;
 
import java.time.Duration;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
 
import org.testng.ITestResult;
import org.testng.annotations.*;
 
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
 
public class TestCase {
 
    WebDriver driver;
    ExtentReports extent;
    ExtentTest test;
 
    @BeforeSuite
    public void setupReport() {
        extent = Report.getReportObject(); // Ensure ExtentManager is implemented correctly
    }
 
    @BeforeMethod
    public void launchBrowser() {
    	System.setProperty("webdriver.chrome.driver","C:\\Users\\inturi.dhineesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com");
    }
 
    @Test
    public void testCase1() {
        test = extent.createTest("testCase1 - Search Laptop");
        driver.findElement(By.name("q")).sendKeys("laptop");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }
 
    @Test
    public void testCase2() {
        test = extent.createTest("testCase2 - Search TV");
        driver.findElement(By.name("q")).sendKeys("tv");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }
 
    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail(result.getThrowable());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("Test skipped");
        }
        driver.quit();
    }
 
    @AfterSuite
    public void flushReport() {
        extent.flush();
    }
}