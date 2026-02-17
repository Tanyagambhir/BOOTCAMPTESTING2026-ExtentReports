package Extent_reports;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import liabrary.Reuseability;

public class verify_login_page {
	WebDriver driver;
	ExtentReports report;
	ExtentTest logger;
	
	@Test
	public void verifytitle() {
		report = new ExtentReports("C:\\Testing_complete_material\\Selenium\\extent reports.html");
		logger=report.startTest("verify page title using assert");
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		logger.log(LogStatus.INFO, "browser launch successfully");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("user-name")).sendKeys("standard-user");
		
		logger.log(LogStatus.INFO, "Enter the user in edit box");
		driver.findElement(By.id("password")).sendKeys("secret-sauce2");
		
		logger.log(LogStatus.INFO, "Enter the password in edit box");
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		
		logger.log(LogStatus.INFO, "click on sign in button");
		Assert.assertTrue(driver.getTitle().contains("Swag Labs"),"user not able to login successfully invalid");
		System.out.println("user able to login successfully - valid crediantials");
		
		logger.log(LogStatus.PASS, "user login to the application successfully");
	}
	@AfterMethod
	
	public void tearDown(ITestResult result) {
		if ( result.getStatus()==ITestResult.FAILURE) {
			String screenShotPath = Reuseability.getCurrentDateTime();
			logger.log(LogStatus.FAIL,screenShotPath );
			
		}
		report.endTest(logger);
		report.flush();
		driver.get("C:\\Testing_complete_material\\Selenium\\extent reports.html");
	}

}
