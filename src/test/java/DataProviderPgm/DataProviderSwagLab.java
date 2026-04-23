package DataProviderPgm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderSwagLab {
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
		
		Object[][] data = new Object[3][2];
		data[0][0]="standard_user";
		data[0][1]="secret_sauce";
		
		data[1][0]="locked_out_user";
		data[1][1]="secret_sauce";
		
		data[2][0]="problem_user";
		data[2][1]="secret_sauce";
		return data;
		
		
	}
	
	@AfterMethod
	public void close() {
		driver.quit();
	}

}
