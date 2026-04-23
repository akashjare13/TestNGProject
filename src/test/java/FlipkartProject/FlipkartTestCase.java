package FlipkartProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FlipkartTestCase {
	WebDriver driver;
	
	@Test(dataProvider = "data")
	public void testCase(String Url, String MobileNo,String SearchItem, String MobileText, String logOut) throws InterruptedException {
	
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		LoginFlipkart loginFlipkart = new LoginFlipkart(driver);
		loginFlipkart.openUrl(Url);
		loginFlipkart.login(MobileNo);
		SearchProduct searchProduct = new SearchProduct(driver);
		searchProduct.searchProduct(SearchItem,MobileText);
		LogoutFlipkart logoutFlipkart = new LogoutFlipkart(driver);
		logoutFlipkart.logout(logOut);
		driver.quit();
	}
	
	@DataProvider(name = "data")
	public Object[][] getObject(){
		
		return new Object[][] {
			{"https://www.flipkart.com/","8655075856","redmi14","REDMI Note 14 SE 5G (Titan Black, 128 GB)","Logout"}
		};
	}
	

}
