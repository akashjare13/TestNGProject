package ExtentReport;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReport {
	
	public static ExtentHtmlReporter reporter;
	
	public static ExtentReports extent;
	
	
	public static ExtentReports getReportInstance() {
		
		if(extent == null){
			reporter = new ExtentHtmlReporter("Reports/OrangeHRMReport.html");
			reporter.config().setReportName("OrangeHRM Login Test");
			reporter.config().setDocumentTitle("Automation Report");
			
			extent = new ExtentReports();
			extent.attachReporter(reporter);
			
			extent.setSystemInfo("Domain", "OrangeHrmlive.com");
			extent.setSystemInfo("Browser name", "Chrome");
			extent.setSystemInfo("Host", "Depolyed");
			extent.setSystemInfo("TesterName", "Akash");
			
			reporter.config().setTheme(Theme.DARK);
			
		}
		return extent;
	}

}
