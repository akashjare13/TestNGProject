package XMLFile;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserEx {
	WebDriver driver;
	
	@Parameters("Browser")
	@BeforeTest
	public void setup(String Web) {
		if(Web.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}
		else if(Web.equalsIgnoreCase("FireFox")) {
			driver = new FirefoxDriver();
		}
		else if(Web.equalsIgnoreCase("Edge")){
			driver = new EdgeDriver();
		}
		else
		{
		System.out.println("Invalid Browser Name");	
		
		}
	}
	
	@Test
	public void test() throws InterruptedException {
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(2000);
	}
	
	@AfterTest
	public void close() {
		driver.quit();
	}

}
