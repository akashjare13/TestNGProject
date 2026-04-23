package DataProviderPgm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderNewToursRegister {

	WebDriver driver;

	@BeforeMethod
	public void openBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/newtours/");

	}

	@Test(dataProvider = "registerData")
	public void register(String fname, String lname, String phoneNum, String email, String add, String city,
			String state, String postalCode, String countryName, String uname, String password,
			String confirmPassword) {
		// register
		driver.findElement(By.xpath("//a[text()=\"REGISTER\"]")).click();
		// first name
		driver.findElement(By.xpath("//input[@name=\"firstName\"]")).sendKeys(fname);
		// last name
		driver.findElement(By.xpath("//input[@name=\"lastName\"]")).sendKeys(lname);
		// phone number
		driver.findElement(By.xpath("//input[@name=\"phone\"]")).sendKeys(phoneNum);
		// Email
		driver.findElement(By.id("userName")).sendKeys(email);
		// Address
		driver.findElement(By.xpath("//input[@name=\"address1\"]")).sendKeys(add);
		// city
		driver.findElement(By.xpath("//input[@name=\"city\"]")).sendKeys(city);
		// state
		driver.findElement(By.xpath("//input[@name=\"state\"]")).sendKeys(state);
		// postal code
		driver.findElement(By.xpath("//input[@name=\"postalCode\"]")).sendKeys(postalCode);
		// country
		WebElement country = driver.findElement(By.xpath("//select[@name=\"country\"]"));
		Select selectCountry = new Select(country);
		selectCountry.selectByVisibleText(countryName);
		// user name
		driver.findElement(By.xpath("//input[@id=\"email\"]")).sendKeys(uname);
		// password
		driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys(password);
		// Confirm password
		driver.findElement(By.xpath("//input[@name=\"confirmPassword\"]")).sendKeys(confirmPassword);
		// submit button
		driver.findElement(By.xpath("//input[@name=\"submit\"]")).click();
		// get Text of username
		WebElement usernameMatch = driver.findElement(By.xpath("//b[contains(text(),\"Note: Your\")]"));
		//System.out.println(usernameMatch.getText());
		String actualname = usernameMatch.getText();
		String actualUserName = actualname.split(" ")[5];
		String expectedUserName = uname + ".";
		Assert.assertEquals(actualUserName, expectedUserName, "Assert Failed that username is not match");

	}

	@DataProvider(name = "registerData")
	public Object[][] getData() {

		return new Object[][] {
				{ "ABC", "CBA", "1234567890", "abc@gmail.com", "Thane", "Thane", "Maharashtra", "122345", "INDIA",
						"Abc", "Abc123", "Abc123" },
				{ "XYZ", "ZYX", "9876543210", "xyz@gmail.com", "Thane", "Thane", "Maharashtra", "122345", "INDIA",
						"Xyz", "Xyz123", "Xyz123" }, };
	}

	@AfterMethod
	public void close() {
		 driver.quit();
	}

}
