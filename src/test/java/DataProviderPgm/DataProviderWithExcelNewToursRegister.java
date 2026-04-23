package DataProviderPgm;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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

public class DataProviderWithExcelNewToursRegister {
	WebDriver driver;

	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/newtours/");
	}

	@Test(dataProvider = "data")
	public void registerNewTours(String fname, String lname, String phoneNum, String email, String address, String city,
			String state, String postalCode, String country, String uname, String password, String confirmPassword) {
		driver.findElement(By.xpath("//a[text()=\"REGISTER\"]")).click();
		driver.findElement(By.xpath("//input[@name=\"firstName\"]")).sendKeys(fname);
		driver.findElement(By.xpath("//input[@name=\"lastName\"]")).sendKeys(lname);
		driver.findElement(By.xpath("//input[@name=\"phone\"]")).sendKeys(phoneNum);
		driver.findElement(By.id("userName")).sendKeys(email);
		driver.findElement(By.xpath("//input[@name=\"address1\"]")).sendKeys(address);
		driver.findElement(By.xpath("//input[@name=\"city\"]")).sendKeys(city);
		driver.findElement(By.xpath("//input[@name=\"state\"]")).sendKeys(state);
		driver.findElement(By.xpath("//input[@name=\"postalCode\"]")).sendKeys(postalCode);
		WebElement countries = driver.findElement(By.xpath("//select[@name=\"country\"]"));
		Select selectcountry = new Select(countries);
		selectcountry.selectByVisibleText(country);
		driver.findElement(By.id("email")).sendKeys(uname);
		driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys(password);
		driver.findElement(By.xpath("//input[@name=\"confirmPassword\"]")).sendKeys(confirmPassword);
		driver.findElement(By.xpath("//input[@name=\"submit\"]")).click();
		// get Text of username
		WebElement usernameMatch = driver.findElement(By.xpath("//b[contains(text(),\"Note: Your\")]"));
		 System.out.println(usernameMatch.getText());
		String actualname = usernameMatch.getText();
		String actualUserName = actualname.split(" ")[5];
		String expectedUserName = uname + ".";
		Assert.assertEquals(actualUserName, expectedUserName, "Assert Failed that username is not match");

	}

	@DataProvider(name = "data")
	public Object[][] getData() throws IOException {
		// Fetch the file
		File file = new File("C:\\NetTech\\Selenium\\Notes\\ExcelReadFile2.xlsx");
		// Read the File
		FileInputStream fis = new FileInputStream(file);
		// Read the WorkBook
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		// Read the Sheet
		XSSFSheet sheet = wb.getSheet("NewToursRegister");
		// Row Count and Cell Count
		int rowCount = sheet.getLastRowNum();
		int colCount = sheet.getRow(0).getLastCellNum();
		Object[][] obj = new Object[rowCount][colCount];

		for (int i = 0; i < rowCount; i++) {
			XSSFRow row = sheet.getRow(i + 1);

			for (int j = 0; j < colCount; j++) {
				XSSFCell cell = row.getCell(j);
				if (cell.getCellType() == CellType.NUMERIC) {
					// Convert Integer to String
					DataFormatter dataFormatter = new DataFormatter();
					String value = dataFormatter.formatCellValue(cell);
					obj[i][j] = value;
					System.out.println("print numeric value: " + obj[i][j]);

				} else if (cell.getCellType() == CellType.STRING) {
					String cellValue = cell.getStringCellValue();
					obj[i][j] = cellValue;
					System.out.println("print string value: " + obj[i][j]);
				}
			}

		}
		return obj;

	}
	
	
	@AfterMethod
	public void close() {
		driver.quit();
	}

}
