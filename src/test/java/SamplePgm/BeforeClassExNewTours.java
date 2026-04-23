package SamplePgm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BeforeClassExNewTours {

	
	WebDriver driver;
	@BeforeClass
	public void OpenBrowser() {
		System.out.println("Open Browser");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/newtours/");
		
	}
	

	@Test
	public void Login() {
		driver.findElement(By.name("userName")).sendKeys("abc");
		driver.findElement(By.name("password")).sendKeys("12345");
		driver.findElement(By.name("submit")).click();
	}
	
	@AfterClass
	public void close() throws InterruptedException {
		System.out.println("Close Browser");
		Thread.sleep(2000);
		driver.close();
	}
	

}
