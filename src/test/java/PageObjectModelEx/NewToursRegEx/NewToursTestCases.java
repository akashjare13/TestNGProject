package PageObjectModelEx.NewToursRegEx;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewToursTestCases {
	
	
	WebDriver driver;
	RegisterPagePom registerPagePom;
	SignInPom signInPom;
	
	@BeforeTest
	public void openBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/newtours/");
		
	}
	
	@Test
	public void register() throws InterruptedException {
		registerPagePom = new RegisterPagePom(driver);
		registerPagePom.clickOnRegister();
		registerPagePom.enterFirstName("Abc");
		registerPagePom.enterLastName("XYZ");
		registerPagePom.enterPhone("1234567890");
		registerPagePom.enterEmail("abc@gmail.com");
		registerPagePom.enterAddress("Thane");
		registerPagePom.enterCity("Thane");
		registerPagePom.enterState("Maharashatra");
		registerPagePom.enterPostalCode("122345");
		registerPagePom.enterCountry("INDIA");
		Thread.sleep(2000);
		registerPagePom.catchException();
		registerPagePom.enterUserName("Abc123");
		registerPagePom.enterPassword("Abc@123");
		registerPagePom.enterConfirmPassword("Abc@123");
		registerPagePom.clickOnSubmitBtn();
	}
	
	
	@Test(dependsOnMethods = "register")
	public void signIn() {
		signInPom = new SignInPom(driver);
		signInPom.clickOnSignIn();
		signInPom.enterUserName("Abc@123");
		signInPom.enterPassword("Abc@123");
		registerPagePom.clickOnSubmitBtn();
		String actual = signInPom.loginSucess();
		String expected = "Login Successfully";
		Assert.assertEquals(actual, expected, "Login Failed");
		
		
	}
	
	@AfterTest
	public void closeBrowser() {
		driver.quit();
	}

}
