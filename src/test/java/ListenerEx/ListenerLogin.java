package ListenerEx;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ListenerPgm.ListenerEx.class)
public class ListenerLogin {
	WebDriver  driver;
	
	@Test
	public void login() {
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}
	
	//forcefully failed this test as to verify listener
	@Test
	public void TestToFail() {
		System.out.println("This method is to test failed");
		Assert.assertTrue(false);
	}
	
	//forcefully skipped this test as to verify listener
		@Test
		public void TestToSkipped() {
			System.out.println("This method is to test skipped");
			throw new SkipException("test case skipped");
		}

}
