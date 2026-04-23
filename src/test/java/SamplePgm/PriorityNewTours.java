package SamplePgm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PriorityNewTours {
	
	WebDriver driver;
	@Test(priority=1)
	public void OpenBrowser() {
		System.out.println("Open Browser");
		driver = new ChromeDriver();
		
	}
	
	@Test(priority=2)
	public void LaunchURL() {
		System.out.println("Launch URL");
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/newtours/");
	}

	@Test(priority=3)
	public void Login() {
		driver.findElement(By.name("userName")).sendKeys("abc");
		driver.findElement(By.name("password")).sendKeys("12345");
		driver.findElement(By.name("submit")).click();
	}

}
