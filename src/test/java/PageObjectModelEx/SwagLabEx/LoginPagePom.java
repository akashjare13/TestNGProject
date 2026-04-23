package PageObjectModelEx.SwagLabEx;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPagePom {
	
	WebDriver driver;
	
	public LoginPagePom(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}
	
	By userName = By.id("user-name");
	By password = By.id("password");
	By loginBtn = By.id("login-button");

	
	public void enterUserName(String uName) {
		driver.findElement(userName).sendKeys(uName);
	}
	
	public void enterPassword(String pass) {
		driver.findElement(password).sendKeys(pass);
	}
	
	public void clickOnLoginBtn() {
		driver.findElement(loginBtn).click();
	}
	
	public String pageTitle() {
		return driver.getTitle();
	}

}
