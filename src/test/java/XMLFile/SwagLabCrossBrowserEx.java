package XMLFile;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SwagLabCrossBrowserEx {
	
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

	@Test(priority = 1)
	public void openBrowser() {
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}

	@Test(priority = 2)
	public void AddProducts() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		// first item add to cart
		driver.findElement(By.xpath("(//button[text()=\"Add to cart\"])[1]")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class=\"inventory_item_name \"])[2]")));
		Thread.sleep(5000);
		// second item title
		driver.findElement(By.xpath("(//div[@class=\"inventory_item_name \"])[2]")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@name=\"add-to-cart\"]")));
		// add to cart
		driver.findElement(By.xpath("//button[@name=\"add-to-cart\"]")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@name=\"back-to-products\"]")));
		// Back to products
		driver.findElement(By.xpath("//button[@name=\"back-to-products\"]")).click();
	
	}

	@Test(priority = 3)
	public void AddToCart(){
		// add to cart
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class=\"shopping_cart_link\"]")));
		driver.findElement(By.xpath("//a[@class=\"shopping_cart_link\"]")).click();

	}

	@Test(priority = 4)
	public void Checkout(){
		WebElement checkoutBtn = driver.findElement(By.id("checkout"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)", checkoutBtn);
		checkoutBtn.click();
	}

	@Test(priority = 5)
	public void InformationPage() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder=\"First Name\"]")));
		// First name
		driver.findElement(By.xpath("//input[@placeholder=\"First Name\"]")).sendKeys("Abc");
	
		// last name
		driver.findElement(By.xpath("//input[@placeholder=\"Last Name\"]")).sendKeys("Xyz");
		

		// zip code
		driver.findElement(By.xpath("//input[@placeholder=\"Zip/Postal Code\"]")).sendKeys("123456");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement continueBtn = driver.findElement(By.id("continue"));
		js.executeScript("arguments[0].scrollIntoView(true)", continueBtn);
		// continue
		continueBtn.click();
		

	}

	@Test(priority = 6)
	public void finish() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.id("finish")));
		driver.findElement(By.id("finish")).click();

		// back-to-home
		driver.findElement(By.id("back-to-products")).click();

	}
	
	@AfterTest
	public void close() {
		driver.quit();
	}


}
