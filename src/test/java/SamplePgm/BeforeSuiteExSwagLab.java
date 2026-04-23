package SamplePgm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BeforeSuiteExSwagLab {
	
	WebDriver driver;
	@BeforeSuite
	public void OpenBrowser() {
		System.out.println("Open Browser");
		driver = new ChromeDriver();
		
	}
	
	@BeforeTest
	public void LaunchURL() {
		System.out.println("Launch URL");
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}

	@Test
	public void Login() {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}
	
	
	@AfterTest
	public void Close() throws InterruptedException {
		Thread.sleep(2000);
		driver.close();
	}
	
	@AfterSuite
	public void suiteClose() {
		System.out.println("After suite");
	}


}
