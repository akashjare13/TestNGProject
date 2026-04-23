package SamplePgm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class AssertforVariousWebsite {
	WebDriver driver;

	@Parameters("Browser")
	@BeforeTest
	public void setup(String web) {
		if (web.equals("Chrome")) {
			driver = new ChromeDriver();
		} else if (web.equals("FireFox")) {
			driver = new FirefoxDriver();
		} else if (web.equals("Edge")) {
			driver = new EdgeDriver();
		} else {
			System.out.println("Invalid Browser Name");

		}

	}

	@Test(priority = 1)
	public void swagLabLogin() {

		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		String actual = driver.getTitle();
		// System.out.println(actual);
		String expected = "Swag Labs";
		Assert.assertEquals(actual, expected, "Assert Failed as not match the Title");

	}
	
	@Test(priority = 2)
	public void demoQA() {
		driver.get("https://demoqa.com/");
		String actual = driver.getTitle();
		String expected = "demosite";
		Assert.assertEquals(actual, expected,"Assert Failed as not match the Title");
	}
	
	@Test(priority = 3)
	public void orangeHRM() {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name=\"username\"]")));
		driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[text()=\" Login \"]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()=\"Admin\"]")));
		String actual = driver.getTitle();
		String expected = "OrangeHRM";
		Assert.assertEquals(actual, expected,"Assert Failed as not match the Title");
	}

	@Test(priority = 4)
	public void newTours() {
		driver.get("https://demo.guru99.com/test/newtours/");
		String actual = driver.getTitle();
		String expected = "Welcome: Mercury Tours";
		Assert.assertEquals(actual, expected,"Assert Failed as not match the Title");
	}
	
	@AfterTest
	public void close() {
		driver.quit();
	}
}
