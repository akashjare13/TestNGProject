package ExtentReport;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ReportGeneratorDemoQA {
	
	WebDriver driver;
	
	ExtentHtmlReporter extentHtmlReporter;
	
	ExtentReports extentReports;
	
	ExtentTest extentTest;
	
	String url = "https://demoqa.com/broken";
	
	@BeforeSuite
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		extentHtmlReporter = new ExtentHtmlReporter("Reports/DemoQAReport.html");
		
		extentReports = new ExtentReports();
		
		extentReports.attachReporter(extentHtmlReporter);
		extentReports.setSystemInfo("Domain", "demoqa.com");
		extentReports.setSystemInfo("Browser Name", "Chrome");
		extentReports.setSystemInfo("Host", "Deployed");
		extentReports.setSystemInfo("Tester Name", "Akash");
		
		extentHtmlReporter.config().setReportName("DemoQA Report");
		extentHtmlReporter.config().setTheme(Theme.DARK);
		
	}
	
	@BeforeMethod
	public void setStatusResult(ITestResult it) {
		
		if(it.getStatus()==ITestResult.SUCCESS) {
			extentTest.log(Status.PASS, MarkupHelper.createLabel(it.getName()+"Test case Pass", ExtentColor.GREEN));
			extentTest.fail(it.getThrowable());
		}
		
		else if(it.getStatus()==ITestResult.FAILURE) {
			extentTest.log(Status.FAIL, MarkupHelper.createLabel(it.getName()+"Test Case Fail", ExtentColor.RED));
			extentTest.fail(it.getThrowable());
		}
	}
	
	@AfterSuite
	public void tearDown() {
		driver.quit();
		extentReports.flush();
	}
	
	

}
