package PageObjectModelEx.SwagLabEx;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTestCase {
	WebDriver driver;
	String expectedTitle = "Swag Labs";
	
	
	@BeforeMethod
	public void openBrowser() {
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@Test(priority = 1)
	public void loginStd() {
		LoginPagePom loginPage = new LoginPagePom(driver);
		loginPage.enterUserName("standard_user");
		loginPage.enterPassword("secret_sauce");
		loginPage.clickOnLoginBtn();
		String actualTitle = loginPage.pageTitle();
		Assert.assertEquals(actualTitle, expectedTitle, "Title not Matched");
		
	}
	
	@Test(priority = 2)
	public void loginProblem() {
		LoginPageFactory loginPageFactory = new LoginPageFactory(driver);
		loginPageFactory.enterUserName("problem_user");
		loginPageFactory.enterPassword("secret_sauce");
		loginPageFactory.clickOnLoginBtn();
		String actualTitle = loginPageFactory.pageTitle();
		Assert.assertEquals(actualTitle, expectedTitle, "Title not Matched");
	}
	
	@AfterMethod
	public void closeBrowser() {
		driver.quit();
	}
	

}
