package SeleniumGrid;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;



public class GridEx {
	
	@Test
	public void runGridTest() throws MalformedURLException {
		
		WebDriver driver;
		DesiredCapabilities cap = new DesiredCapabilities();
		cap.setBrowserName("chrome");
		cap.setPlatform(Platform.WIN11);
		
		driver = new RemoteWebDriver(new URL("http://10.45.18.221:5555"),cap);
		
		
		String url = "https://demo.guru99.com/test/newtours/";
		driver.get(url);
		
		driver.findElement(By.name("userName")).sendKeys("Abc123");
		driver.findElement(By.name("password")).sendKeys("Abc@123");
		driver.findElement(By.name("submit")).click();
		driver.quit();
	}

}
