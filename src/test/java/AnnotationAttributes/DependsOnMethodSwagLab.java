package AnnotationAttributes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class DependsOnMethodSwagLab {

	WebDriver driver;
	
	@BeforeSuite
	public void testStart() {
		System.out.println("Test Started");
	}
	
	@Test
	public void openBrowser() {
		driver = new ChromeDriver();
		
	}
	
	@Test(dependsOnMethods = "openBrowser")
	public void launchUrl () {
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test(dependsOnMethods = "launchUrl")
	public void login() {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}
	
	@AfterSuite
	public void testEnd() throws InterruptedException {
		System.out.println("Test End");
		Thread.sleep(3000);
		driver.quit();
		
	}
}
