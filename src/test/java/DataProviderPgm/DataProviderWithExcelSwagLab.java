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
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderWithExcelSwagLab {

WebDriver driver;
	
	@BeforeMethod
	public void openBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}
	
	
	@Test(dataProvider = "data")
	public void login(String uname, String pass) {
		driver.findElement(By.id("user-name")).sendKeys(uname);
		driver.findElement(By.id("password")).sendKeys(pass);
		driver.findElement(By.id("login-button")).click();
		
	}
	
	
	@DataProvider(name="data")
	public Object[][] getData() throws IOException{
		
		//Fetch the file
		File file = new File("C:\\NetTech\\Selenium\\Notes\\ExcelReadFile2.xlsx");
		//Read the file
		FileInputStream fis= new FileInputStream(file);
		//Read the Workbook
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		//Read the Sheet
		XSSFSheet sheet = wb.getSheet("SwagLab");
		//rowcount 
		int rowCount = sheet.getLastRowNum();
		int colCount = sheet.getRow(0).getLastCellNum();
		
		Object[][] obj = new Object[rowCount][colCount];
		
		for(int i=0;i<rowCount;i++) {
			//For Row
			XSSFRow row = sheet.getRow(i +1);
			
			//For Cell
			for(int j=0;j<colCount;j++) {
				XSSFCell cell = row.getCell(j);
				if(cell.getCellType()== CellType.NUMERIC) {
					//Convert Integer to String
					DataFormatter dataFormat = new DataFormatter();
					String value = dataFormat.formatCellValue(cell);
					obj[i][j]= value;
					System.out.println("print numeric data: "+ obj[i][j]);
				}
				else if(cell.getCellType()==CellType.STRING) {
					String cellValue = cell.getStringCellValue();
					obj[i][j]=cellValue;
					System.out.println("Print String data: "+ obj[i][j]);
				}
			}
			
		}
		
		wb.close();
		fis.close();
		return obj;
		
		
		
		
		
	}
	
	@AfterMethod
	public void close() {
		driver.quit();
	}
	
}
