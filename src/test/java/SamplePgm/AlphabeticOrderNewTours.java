package SamplePgm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AlphabeticOrderNewTours {
	
	WebDriver driver;
	@Test
	public void AOpenBrowser() {
		System.out.println("Open Browser");
		driver = new ChromeDriver();
		
	}
	
	@Test
	public void BLaunchURL() {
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
	

}
