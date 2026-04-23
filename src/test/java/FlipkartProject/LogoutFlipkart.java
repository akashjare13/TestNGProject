package FlipkartProject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class LogoutFlipkart {

	WebDriver driver;
	
	public LogoutFlipkart(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver= driver;
	}
	
	public void logout(String logout) {
		WebElement profile = driver.findElement(By.xpath("(//div[@class=\"UGFyTG\"])[1]"));
		Actions action = new Actions(driver);
		action.moveToElement(profile);
		
		List<WebElement> profileOption = driver.findElements
				(By.xpath("//ul[@class=\"QBq0w9 undefined\"]//li//a//div[@class=\"f6F1B4\"]"));
		
		for(WebElement options : profileOption) {
			if(options.getText().equalsIgnoreCase(logout)) {
				options.click();
				break;
			}
			
		}
		
		
		
		
		
	}
}
