package FlipkartProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginFlipkart {
	WebDriver driver;
	WebDriverWait wait;
	
	public LoginFlipkart(WebDriver driver) {
		this.driver = driver;
		 this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}
	
	
	public void openUrl(String url) {
		driver.get(url);
	}
	
	public void login(String mobileNo) throws InterruptedException {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class=\"q7ywiQ\"]//span[@role=\"button\"]")));
		WebElement cross = driver.findElement(By.xpath("//div[@class=\"q7ywiQ\"]//span[@role=\"button\"]"));
		cross.click();
		WebElement login = driver.findElement(By.xpath("//span[text()=\"Login\"]"));
		login.click();
		WebElement mobile = driver.findElement(By.xpath("//div[@class=\"XizdcU Zl53fz\"]//input[@type=\"text\"]"));
		//mobile.click();
		Thread.sleep(2000);
		mobile.sendKeys(mobileNo);
		WebElement requestOtp = driver.findElement(By.xpath("//button[text()=\"Request OTP\"]"));
		requestOtp.click();
		Thread.sleep(20000);
	}
}
