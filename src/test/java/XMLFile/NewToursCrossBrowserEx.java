package XMLFile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class NewToursCrossBrowserEx {
	WebDriver driver;

	@Parameters("Browser")
	@BeforeTest
	public void setup(String web) {
		if (web.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		} else if (web.equals("FireFox")) {
			driver = new FirefoxDriver();
		} else if (web.equals("Edge")) {
			driver = new EdgeDriver();
		} else {
			System.out.println("Invaid Browser Name");
		}

	}

	@BeforeMethod
	public void openBrowser() {
		driver.get("https://demo.guru99.com/test/newtours/");
		driver.manage().window().maximize();
	}

	@Test(priority = 1)
	public void register() throws InterruptedException {
		// register
		driver.findElement(By.xpath("//a[text()=\"REGISTER\"]")).click();
		// first name
		driver.findElement(By.xpath("//input[@name=\"firstName\"]")).sendKeys("Dummy");
		// last name
		driver.findElement(By.xpath("//input[@name=\"lastName\"]")).sendKeys("User");
		// phone number
		driver.findElement(By.xpath("//input[@name=\"phone\"]")).sendKeys("9876543210");
		// Email
		driver.findElement(By.id("userName")).sendKeys("dummy@gmail.com");
		// Address
		driver.findElement(By.xpath("//input[@name=\"address1\"]")).sendKeys("Thane");
		// city
		driver.findElement(By.xpath("//input[@name=\"city\"]")).sendKeys("Thane");
		// state
		driver.findElement(By.xpath("//input[@name=\"state\"]")).sendKeys("Maharashtra");
		// postal code
		driver.findElement(By.xpath("//input[@name=\"postalCode\"]")).sendKeys("122345");
		// username
		driver.findElement(By.xpath("//input[@id=\"email\"]")).sendKeys("DummyUser");
		// password
		driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("Dummy123");
		// Confirm password
		driver.findElement(By.xpath("//input[@name=\"confirmPassword\"]")).sendKeys("Dummy123");
		// submit button
		driver.findElement(By.xpath("//input[@name=\"submit\"]")).click();
		Thread.sleep(3000);

	}

	@Test(priority = 2)
	public void signIn() throws InterruptedException {
		// User Name
		driver.findElement(By.xpath("//input[@name=\"userName\"]")).sendKeys("DummyUser");
		// Password
		driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("Dummy123");
		// submit
		driver.findElement(By.xpath("//input[@name=\"submit\"]")).click();
		// login successfully
		String actual = driver.findElement(By.xpath("//h3[text()=\"Login Successfully\"]")).getText();
		String expected = "Login Successfully";
		Assert.assertEquals(actual,expected,"Assert Failed as the two string is not equal");

		Thread.sleep(2000);
	}
	
	@Test(priority = 3)
	public void flight() {
		WebElement flightBtn = driver.findElement(By.xpath("//a[text()=\"Flights\"]"));
		flightBtn.click();

		// Round Trip radio button
		WebElement roundTrip = driver.findElement(By.xpath("//input[@value=\"roundtrip\"]"));
		roundTrip.click();

		// One Way
		WebElement oneWay = driver.findElement(By.xpath("//input[@value=\"oneway\"]"));
		oneWay.click();

		// Passenger Count
		WebElement passengerCount = driver.findElement(By.xpath("//select[@name=\"passCount\"]"));
		Select selectpassenger = new Select(passengerCount);
		selectpassenger.selectByVisibleText("2");

		// Departing from
		WebElement departFrom = driver.findElement(By.xpath("//select[@name=\"fromPort\"]"));
		Select selectdepartfrom = new Select(departFrom);
		selectdepartfrom.selectByVisibleText("New York");

		// Month on
		WebElement monthOn = driver.findElement(By.xpath("//select[@name=\"fromMonth\"]"));
		Select selectMonthOn = new Select(monthOn);
		selectMonthOn.selectByVisibleText("November");

		//popup random
		try {
			driver.findElement(By.xpath("//div[@class=\"cb-close\"]")).click();
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		// Date on
		WebElement dateOn = driver.findElement(By.xpath("//select[@name=\"fromDay\"]"));
		Select selectDateOn = new Select(dateOn);
		selectDateOn.selectByVisibleText("15");

		// Arriving In
		WebElement departTo = driver.findElement(By.xpath("//select[@name=\"toPort\"]"));
		Select selectdepartto = new Select(departTo);
		selectdepartto.selectByVisibleText("London");

		//Return Month
		WebElement returnMonth = driver.findElement(By.xpath("//select[@name=\"toMonth\"]"));
		Select selectReturnMonth = new Select(returnMonth);
		selectReturnMonth.selectByVisibleText("November");
		//Return Date
		WebElement returnDate = driver.findElement(By.xpath("//select[@name=\"toDay\"]"));
		Select selectReturnDate = new Select(returnDate);
		selectReturnDate.selectByVisibleText("18");
		
		// Economy Class
		WebElement economyClass = driver.findElement(By.xpath("//input[@value=\"Coach\"]"));
		economyClass.click();

		// Business class
		WebElement businessClass = driver.findElement(By.xpath("//input[@value=\"Business\"]"));
		businessClass.click();

		// First class
		WebElement firstClass = driver.findElement(By.xpath("//input[@value=\"First\"]"));
		firstClass.click();
		
		//Airline Preference 
		WebElement airlinePreference = driver.findElement(By.xpath("//select[@name=\"airline\"]"));
		Select selectAirline = new Select(airlinePreference);
		selectAirline.selectByVisibleText("Blue Skies Airlines");
		
		//Continue
		driver.findElement(By.xpath("//input[@name=\"findFlights\"]")).click();
		
		//Back to Home
		driver.findElement(By.xpath("(//a//img)[3]")).click();

	}

	@AfterTest
	public void close() {
		driver.quit();
	}

}
