package SamplePgm;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GoogleSearch {
	

	WebDriver driver;
	
	@BeforeMethod
	public void openBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
	}
	
	@Test
	public void SearchFlipkart() throws InterruptedException {
		WebElement search = driver.findElement(By.xpath("//textarea[@title=\"Search\"]"));
		search.sendKeys("Flipkart");
		search.sendKeys(Keys.ENTER);
		Thread.sleep(3000);
		
	}
	
	@Test
	public void SearchAmazon() throws InterruptedException {
		WebElement search = driver.findElement(By.xpath("//textarea[@title=\"Search\"]"));
		search.sendKeys("Amazon");
		search.sendKeys(Keys.ENTER);
		Thread.sleep(3000);
		
	}
	
	@AfterMethod
	public void close() {
		driver.quit();
	}
}
