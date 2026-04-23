package FlipkartProject;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class SearchProduct {
	WebDriver driver;
	WebDriverWait wait;

	public SearchProduct(WebDriver driver) {
		this.driver = driver;
		 this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	public void searchProduct(String searchItem, String mobileText) throws InterruptedException {

		WebElement searchItems = driver.findElement(By.xpath("//input[@name=\"q\"]"));
		searchItems.sendKeys(searchItem);
		WebElement searchBtn = driver.findElement(By.xpath("//button[@class=\"XFwMiH\"]"));
		searchBtn.click();
		List<WebElement> listMobile = driver.findElements(By.xpath("//div[@class=\"RG5Slk\"]"));
		for (WebElement mobiles : listMobile) {
			if (mobiles.getText().equalsIgnoreCase(mobileText)) {
				mobiles.click();
				break;
			}
		}
		String parentWindow = driver.getWindowHandle();
		Set<String> allWindows = driver.getWindowHandles();
		for (String windows : allWindows) {
			if (!windows.equals(parentWindow)) {
				driver.switchTo().window(windows);
			}
		}
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement addToCart = driver.findElement(By.xpath("//div[@style=\"transform:translateY(0px) scale(1)\"]"));
		js.executeScript("arguments[0].scrollIntoView(true)", addToCart);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions
				.visibilityOfAllElementsLocatedBy(By.xpath("//div[@style=\"transform:translateY(0px) scale(1)\"]")));
		addToCart.click();

		//Buy now
		//WebElement buyNow = driver.findElement(By.xpath("//div[@class=\"css-g5y9jx\"]//div[text()=\"Buy now\"]"));
		//wait.until(ExpectedConditions
			//	.elementToBeClickable(By.xpath("//div[@class=\"css-g5y9jx\"]//div[text()=\"Buy now\"]")));
	//buyNow.click();
		
		
		Thread.sleep(5000);
		WebElement goToCart = driver.findElement(By.xpath("//div[text()=\"GO TO CART\"]"));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()=\"GO TO CART\"]")));
		goToCart.click();

		Thread.sleep(5000);
		WebElement productText = driver.findElement(By.xpath("//div[text()=\"REDMI Note 14 SE 5G (Titan Black, 128 GB) \"]"));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),\"REDMI Note 14 SE 5G (Titan Black, 128 GB\")]")));
		String expectedText = mobileText;
		String actualText = productText.getText();
		Assert.assertEquals(expectedText, actualText, "Product is not match");

		driver.switchTo().window(parentWindow);

	}
}
