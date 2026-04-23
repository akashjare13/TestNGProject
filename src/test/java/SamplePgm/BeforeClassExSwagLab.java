package SamplePgm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BeforeClassExSwagLab {

	WebDriver driver;

	@BeforeClass
	public void OpenBrowser() {
		System.out.println("Open Browser");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");

	}

	@Test(priority = 1)
	public void Login() {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}

	@Test(priority = 2)
	public void AddProducts() throws InterruptedException {
		// first item add to cart
		driver.findElement(By.xpath("(//button[text()=\"Add to cart\"])[1]")).click();
		Thread.sleep(5000);
		// second item title
		driver.findElement(By.xpath("(//div[@class=\"inventory_item_name \"])[2]")).click();
		Thread.sleep(1000);
		// add to cart
		driver.findElement(By.xpath("//button[@name=\"add-to-cart\"]")).click();
		Thread.sleep(1000);
		// Back to products
		driver.findElement(By.xpath("//button[@name=\"back-to-products\"]")).click();
		Thread.sleep(1000);
	}

	@Test(priority = 3)
	public void AddToCart() throws InterruptedException {
		// add to cart
		driver.findElement(By.xpath("//a[@class=\"shopping_cart_link\"]")).click();
		Thread.sleep(2000);

	}

	@Test(priority = 4)
	public void Checkout() throws InterruptedException {
		driver.findElement(By.id("checkout")).click();
		Thread.sleep(2000);
	}

	@Test(priority = 5)
	public void InformationPage() throws InterruptedException {
		// First name
		driver.findElement(By.xpath("//input[@placeholder=\"First Name\"]")).sendKeys("Abc");
		Thread.sleep(2000);
		// last name
		driver.findElement(By.xpath("//input[@placeholder=\"Last Name\"]")).sendKeys("Xyz");
		Thread.sleep(2000);

		// zip code
		driver.findElement(By.xpath("//input[@placeholder=\"Zip/Postal Code\"]")).sendKeys("123456");
		Thread.sleep(2000);
		// continue
		driver.findElement(By.id("continue")).click();
		Thread.sleep(2000);

	}

	@Test(priority = 6)
	public void finish() throws InterruptedException {
		driver.findElement(By.id("finish")).click();
		Thread.sleep(2000);
		// back-to-home
		driver.findElement(By.id("back-to-products")).click();
		Thread.sleep(2000);
	}

	@AfterClass
	public void close() throws InterruptedException {
		System.out.println("Close Browser");
		// menu button
		driver.findElement(By.id("react-burger-menu-btn")).click();
		Thread.sleep(2000);

		// logout
		driver.findElement(By.xpath("//a[@id=\"logout_sidebar_link\"]")).click();

		Thread.sleep(3000);
		driver.close();
	}

}
