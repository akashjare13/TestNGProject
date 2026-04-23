package SamplePgm;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PropertyFiles {
	WebDriver driver;
	Properties p;
	
	@BeforeMethod
	public void setup() throws IOException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		File file = new File("C:\\Users\\Akash\\eclipse-workspace\\TestNGProject\\ObjectRepo.Properties");
		FileInputStream  fis = new FileInputStream(file);
	    p = new Properties();
		p.load(fis);
		driver.get(p.getProperty("url"));
	}
	
	@Test(priority = 1)
	public void loginstd() throws IOException {
		driver.findElement(By.id(p.getProperty("unameid"))).sendKeys(p.getProperty("usernamestd"));
		driver.findElement(By.id(p.getProperty("passwordid"))).sendKeys(p.getProperty("password"));
		driver.findElement(By.id(p.getProperty("loginBtn"))).click();
	}
	
	@Test(priority = 2)
	public void loginlock() throws IOException {
		driver.findElement(By.id(p.getProperty("unameid"))).sendKeys(p.getProperty("usernamelock"));
		driver.findElement(By.id(p.getProperty("passwordid"))).sendKeys(p.getProperty("password"));
		driver.findElement(By.id(p.getProperty("loginBtn"))).click();
	}
	
	@Test(priority = 3)
	public void loginProblem() throws IOException {
		driver.findElement(By.id(p.getProperty("unameid"))).sendKeys(p.getProperty("usernameproblem"));
		driver.findElement(By.id(p.getProperty("passwordid"))).sendKeys(p.getProperty("password"));
		driver.findElement(By.id(p.getProperty("loginBtn"))).click();
	}
	
	@Test(priority = 4)
	public void loginPerformance() throws IOException {
		driver.findElement(By.id(p.getProperty("unameid"))).sendKeys(p.getProperty("usernameperformance"));
		driver.findElement(By.id(p.getProperty("passwordid"))).sendKeys(p.getProperty("password"));
		driver.findElement(By.id(p.getProperty("loginBtn"))).click();
	}
	@AfterMethod
	public void close() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()=\"Swag Labs\"]")));
		driver.quit();
		
	}

}
