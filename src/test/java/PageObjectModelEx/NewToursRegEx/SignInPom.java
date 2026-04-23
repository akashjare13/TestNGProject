package PageObjectModelEx.NewToursRegEx;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignInPom {

	WebDriver driver;
	
	
	public SignInPom(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}
	
	By signIn = By.xpath("//a[text()=\" sign-in \"]");
	By userName = By.xpath("//input[@name=\"userName\"]");
	By password = By.xpath("//input[@name=\"password\"]");
	By loginSucessText = By.xpath("//table//tbody//td//tr//h3[text()=\"Login Successfully\"]");
	
	
	
	public void clickOnSignIn() {
		driver.findElement(signIn).click();
	}
	
	public void enterUserName(String uName) {
		driver.findElement(userName).sendKeys(uName);
	}
	
	public void enterPassword(String pass) {
		driver.findElement(password).sendKeys(pass);
	}
	
	public String loginSucess() {
		return driver.findElement(loginSucessText).getText();
	}
	
	
	
}
