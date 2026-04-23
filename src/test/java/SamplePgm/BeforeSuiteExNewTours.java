package SamplePgm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BeforeSuiteExNewTours {
	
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
		driver.get("https://demo.guru99.com/test/newtours/");
	}

	@Test
	public void Login() {
		driver.findElement(By.name("userName")).sendKeys("abc");
		driver.findElement(By.name("password")).sendKeys("12345");
		driver.findElement(By.name("submit")).click();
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
