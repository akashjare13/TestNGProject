package ExtentReport;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class SwagLab {
	WebDriver driver;
	ExtentReports extent;
	ExtentTest test;
	
	@BeforeSuite
	public void setupReport() {
		extent = ExtentReportSwagLab.getReportInstance();
	}
	
	@BeforeMethod
	public void setup() {
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void loginTest() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		test = extent.createTest("SwagLab Login Test");
		driver.get("https://www.saucedemo.com/");
		test.info("Open SwagLab Url");
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		test.info("Enter UserName");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		test.info("Enter Password");
		driver.findElement(By.id("login-button")).click();
		test.info("Click on Login");
		
		String actualTitle = driver.getTitle();
		String expctedTitle = "Swag Labs";
		
		
		if(actualTitle.equals(expctedTitle)) {
			test.pass("Login Successful");
		}
		else {
			test.fail("Login Failed");
		}
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
	@AfterSuite
	public void flushReport() {
		extent.flush();
	}

}
