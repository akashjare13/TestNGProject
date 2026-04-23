package ExtentReport;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class OrangeHrm {
	
	WebDriver driver;
	ExtentReports extent;
	ExtentTest test;
	
	@BeforeSuite
	public void setupReport() {
		extent = ExtentReport.getReportInstance();
	}
	
	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void loginTest() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		test = extent.createTest("OrangeHrm Login Test");
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		test.info("Open OrangeHrm Url");
		WebElement userName = driver.findElement(By.xpath("//input[@placeholder=\"Username\"]"));
		userName.sendKeys("Admin");
		test.info("Enter UserName");
		System.out.println();
		WebElement password = driver.findElement(By.xpath("//input[@placeholder=\"Password\"]"));
		password.sendKeys("admin123");
		test.info("Enter Password");
		WebElement loginBtn = driver.findElement(By.xpath("//button[text()=\" Login \"]"));
		loginBtn.click();
		test.info("Click on Login");
		
		String actualTitle = driver.getTitle();
		String expctedTitle = "OrangeHRM";
		
		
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
