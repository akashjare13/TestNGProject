package ExtentReport;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportSwagLab {

	
	public static ExtentHtmlReporter extentHtmlReporter;
	public static ExtentReports extentReports;
	
	public static ExtentReports getReportInstance() {
		
		if(extentReports == null) {
			extentHtmlReporter = new ExtentHtmlReporter("Reports/SwagLabReport.html");
			extentHtmlReporter.config().setReportName("SwagLab Login Test");
			extentHtmlReporter.config().setDocumentTitle("Automation Report");
			
			extentReports = new ExtentReports();
			extentReports.attachReporter(extentHtmlReporter);
				
			extentReports.setSystemInfo("Domain", "saucedemo.com");
			extentReports.setSystemInfo("Browser Name", "FireFox");
			extentReports.setSystemInfo("Host","Depolyed");
			extentReports.setSystemInfo("Tester Name", "Akash");
			
			extentHtmlReporter.config().setTheme(Theme.DARK);
		}
		
		return extentReports;
	}
}
