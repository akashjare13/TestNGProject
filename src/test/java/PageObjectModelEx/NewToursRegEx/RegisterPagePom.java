package PageObjectModelEx.NewToursRegEx;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class RegisterPagePom {
	
	WebDriver driver;
	
	public RegisterPagePom(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}
	
	By register = By.xpath("//a[text()=\"REGISTER\"]");
	By firstName = By.xpath("//input[@name=\"firstName\"]");
	By lastName = By.xpath("//input[@name=\"lastName\"]");
	By phone = By.xpath("//input[@name=\"phone\"]");
	By emailId = By.id("userName");
	By address = By.xpath("//input[@name=\"address1\"]");
	By city = By.xpath("//input[@name=\"city\"]");
	By state = By.xpath("//input[@name=\"state\"]");
	By postalCode = By.xpath("//input[@name=\"postalCode\"]");
	By country = By.xpath("//select[@name=\"country\"]");
	By userName = By.id("email");
	By password = By.xpath("//input[@name=\"password\"]");
	By confirmPassword = By.xpath("//input[@name=\"confirmPassword\"]");
	By submit = By.xpath("//input[@name=\"submit\"]");
	By closeBtn = By.xpath("//div[@class=\"cb-close\"]");
	
	
	public void clickOnRegister() {
		driver.findElement(register).click();
	}
	
	public void enterFirstName(String fName) {
		driver.findElement(firstName).sendKeys(fName);
	}
	
	public void enterLastName(String lName) {
		driver.findElement(lastName).sendKeys(lName);
	}
	
	public void enterPhone(String phoneNo) {
		driver.findElement(phone).sendKeys(phoneNo);
	}
	
	public void enterEmail(String email ) {
		driver.findElement(emailId).sendKeys(email);
	}
	
	public void enterAddress(String add) {
		driver.findElement(address).sendKeys(add);
	}
	
	public void enterCity(String cityName) {
		driver.findElement(city).sendKeys(cityName);
	}
	
	public void enterState(String stateName) {
		driver.findElement(state).sendKeys(stateName);
	}
	
	public void enterPostalCode(String pinCode) {
		driver.findElement(postalCode).sendKeys(pinCode);
	}
	
	public void enterCountry(String countryName) {
		WebElement countrySelect = driver.findElement(country);
		Select select = new Select(countrySelect);
		select.selectByVisibleText(countryName);
		
	}
	
	public void catchException() {
		try {
			driver.findElement(closeBtn).click();
		}
		catch(Exception e){
		System.out.println(e.getMessage());	
		}
	}
	
	public void enterUserName(String uName) {
		driver.findElement(userName).sendKeys(uName);
	}
	
	public void enterPassword(String pass) {
		driver.findElement(password).sendKeys(pass);
	}
	
	public void enterConfirmPassword(String confirmPass) {
		driver.findElement(confirmPassword).sendKeys(confirmPass);
	}
	
	
	public void clickOnSubmitBtn() {
		driver.findElement(submit).click();
	}
	
	public void clickOncloseBtn() {
		driver.findElement(closeBtn).click();
	}
	
	
	
	
	
	
	
	

}
