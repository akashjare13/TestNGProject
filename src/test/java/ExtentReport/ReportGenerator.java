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

public class ReportGenerator {
	
	WebDriver driver;
	// It is used to store the reports at given location
	ExtentHtmlReporter hp;
	
	// It is used to generate the report
	ExtentReports ext;
	
	// It is used to give the label,color
	ExtentTest et;
	
	String url = "https://www.facebook.com/";
	
	
	@BeforeSuite
	public void setup() {
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		hp= new ExtentHtmlReporter("Reports/TestReport.html");
		
		ext = new ExtentReports();
		
		ext.attachReporter(hp);
		ext.setSystemInfo("Domain", "facebook.com");
		ext.setSystemInfo("Browser Name", "Chrome");
		ext.setSystemInfo("Host", "Deployed");
		ext.setSystemInfo("Tester Name", "Akash");
		
		hp.config().setReportName("Test Reports");
		hp.config().setTheme(Theme.DARK);
	}
	
	@BeforeMethod
	public void setStatusResult(ITestResult it) {
		
		if(it.getStatus()==ITestResult.SUCCESS) {
			et.log(Status.PASS, MarkupHelper.createLabel(it.getName()+"Test case Pass", ExtentColor.GREEN));
			et.fail(it.getThrowable());
		}
		else if(it.getStatus()==ITestResult.FAILURE) {
			et.log(Status.FAIL, MarkupHelper.createLabel(it.getName()+"Test case Fail", ExtentColor.RED));
			et.fail(it.getThrowable());
		}
		
	}
	
	
	@AfterSuite
	public void closeReport() {
		driver.quit();
		ext.flush();
	}
	
	

}
