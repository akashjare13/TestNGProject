package DataProviderPgm;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderGoogleSearch {
	WebDriver driver; 
	
	@BeforeMethod
	public void openBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
	}
	
	@Test(dataProvider = "data")
	public void searchOnGoogle(String websiteName) throws InterruptedException {
		WebElement search = driver.findElement(By.id("APjFqb"));
		search.sendKeys(websiteName);
		search.sendKeys(Keys.ENTER);
		Thread.sleep(5000);
	}
	
	@DataProvider(name="data")
	public Object[] getData() {
		
		return new Object[] {
				"Flipkart", "Amazon","Myntra"
		};
	}
	
	@AfterMethod
	public void close() {
		driver.quit();
	}

}
