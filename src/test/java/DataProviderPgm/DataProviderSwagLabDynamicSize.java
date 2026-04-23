package DataProviderPgm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderSwagLabDynamicSize {

	WebDriver driver;
	
	@BeforeMethod
	public void openBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}
	
	
	@Test(dataProvider="data")
	public void login(String uname, String pass) {
		driver.findElement(By.id("user-name")).sendKeys(uname);
		driver.findElement(By.id("password")).sendKeys(pass);
		driver.findElement(By.id("login-button")).click();
	}
	
	
	@DataProvider(name="data")
	public Object[][] getData(){
		
		return new Object[][] {
			{"performance_glitch_user", "secret_sauce"},
			{"error_user", "secret_sauce"},
			{"visual_user", "secret_sauce"}
		};
	}
	
	@AfterMethod
	public void close() {
		driver.quit();
	}
	
}
