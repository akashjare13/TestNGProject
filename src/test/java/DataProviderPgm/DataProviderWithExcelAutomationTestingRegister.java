package DataProviderPgm;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderWithExcelAutomationTestingRegister {

	WebDriver driver;
	
	
	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
			
	}
	
	@Test(dataProvider = "data")
	public void automationRegister(String fname, String lname, String add, String emailAdd, String phoneNum, String gender, String multiHobbie, String language, String skill, String country, String year, String month, String day, String password, String confirmPassword) {
		driver.findElement(By.xpath("//input[@placeholder=\"First Name\"]")).sendKeys(fname);
		driver.findElement(By.xpath("//input[@placeholder=\"Last Name\"]")).sendKeys(lname);
		driver.findElement(By.xpath("//textarea[@ng-model=\"Adress\"]")).sendKeys(add);
		driver.findElement(By.xpath("//input[@ng-model=\"EmailAdress\"]")).sendKeys(emailAdd);
		driver.findElement(By.xpath("//input[@ng-model=\"Phone\"]")).sendKeys(phoneNum);
		
		//Gender
		WebElement  gendersScroll = driver.findElement(By.xpath("//input[@type=\"radio\"]"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", gendersScroll);
		List<WebElement> genders = driver.findElements(By.xpath("//input[@type=\"radio\"]"));
		
		for(WebElement option : genders) {
			
		if(option.getAttribute("value").equalsIgnoreCase(gender)) {
			option.click();
			break;
		}
		//System.out.println(option.getText());
		}
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		//Hobbies
		List<WebElement> hobbies = driver.findElements(By.xpath("//input[@type=\"checkbox\"]"));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type=\"checkbox\"]")));
		//System.out.println(hobbie.size());
		//System.out.println(multiHobbie);
		String[] hobbyArray = multiHobbie.split(",");
		for(String hobby : hobbyArray ) {
		for(WebElement checkbox : hobbies) {
			//System.out.println(checkbox.getAttribute("value"));
			if(checkbox.getAttribute("value").equalsIgnoreCase(hobby.trim())) {
				if(!checkbox.isSelected()) {
					checkbox.click();
				}
				break;
			}
			
		}
		}
		//Languages
		driver.findElement(By.id("msdd")).click();
		List<WebElement> languages = driver.findElements(By.xpath("//ul[contains(@class, \"ui-autocomplete\")]//li"));
		//System.out.println(languages.size());
		String[] langArray = language.split(",");
		for(String languageList : langArray) {
		for(WebElement lang : languages) {
			if(lang.getText().equalsIgnoreCase(languageList.trim())) {
				lang.click();
				break;
			}
		}
		}
		driver.findElement(By.tagName("body")).click();
		
		//Skills
		WebElement skills = driver.findElement(By.id("Skills"));
		Select selectSkill =new Select(skills);
		selectSkill.selectByVisibleText(skill);
		
		//SelectCountry
		wait.until(ExpectedConditions.elementToBeClickable(By.id("select2-country-container")));
		driver.findElement(By.id("select2-country-container")).click();
		List<WebElement> listCountry = driver.findElements(By.xpath("//ul[@id=\"select2-country-results\"]//li"));
		//System.out.println(listCountry.size());
		for(WebElement selectCountry : listCountry) {
			if(selectCountry.getText().equalsIgnoreCase(country)) {
				selectCountry.click();
				break;
			}
		}
		//Date Of Birth
		//Years
		WebElement years = driver.findElement(By.id("yearbox"));
		Select selectYear = new Select(years);
		selectYear.selectByVisibleText(year);
		//Months
		WebElement months = driver.findElement(By.xpath("//select[@placeholder=\"Month\"]"));
		Select selectMonth = new Select(months);
		selectMonth.selectByVisibleText(month);
		//Days
		WebElement days = driver.findElement(By.id("daybox"));
		Select selectDay = new Select(days);
		selectDay.selectByVisibleText(day);
		
		//Password
		driver.findElement(By.id("firstpassword")).sendKeys(password);
		//Confirm Password
		driver.findElement(By.id("secondpassword")).sendKeys(confirmPassword);
		
		
		
	}
	
	
	@DataProvider(name="data")
	public Object[][] getData() throws IOException{
		
		//Fetch the file
		File file = new File("C:\\NetTech\\Selenium\\Notes\\ExcelReadFile2.xlsx");
		//read the file
		FileInputStream fis = new FileInputStream(file);
		//fetch the workbook
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		//fetch the sheet
		XSSFSheet sheet = wb.getSheet("AutomationRegister");
		//RowCount and CellCount
		int rowCount = sheet.getLastRowNum();
		int colCount = sheet.getRow(0).getLastCellNum();
		Object[][] obj = new Object[rowCount][colCount];
		
		for(int i=0;i<rowCount;i++) {
			XSSFRow row = sheet.getRow(i+1);
			
			for(int j=0;j<colCount;j++) {
				XSSFCell cell = row.getCell(j);
				if(cell.getCellType()==CellType.NUMERIC) {
					//Convert Integer to String
					DataFormatter dataFormatter = new DataFormatter();
					String value = dataFormatter.formatCellValue(cell);
					obj[i][j]=value;
					System.out.println("print numeric data: "+ obj[i][j]);
				}
				else if(cell.getCellType()==CellType.STRING) {
					String cellValue = cell.getStringCellValue();
					obj[i][j] = cellValue;
					System.out.println("print string data: "+ obj[i][j]);
				}
			}
		}
		
		
		
		return obj;
		
		
		
	}
	
	@AfterMethod
	public void close() throws InterruptedException {
		Thread.sleep(4000);
		driver.quit();
	}
	
}
