package ExtentReport;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

public class TestReportDemoQa extends ReportGeneratorDemoQA {
	
	@Test
	public void TestResult() throws MalformedURLException, IOException {
		extentTest = extentReports.createTest("Testing data");
		HttpURLConnection httpURLConnection = null;
		String testurl = "";
		List<WebElement> links = driver.findElements(By.xpath("//div[@class=\"col-12 mt-4 col-md-6 col-xl-7\"]//a"));
		Iterator<WebElement> it = links.iterator();
		
		while(it.hasNext()) {
			testurl = it.next().getAttribute("href");
			
			if(testurl==null || testurl.isEmpty()) {
				extentTest.log(Status.FAIL, testurl+"is not having anchor tag or it is empty");
				continue;
			}
			
			if(!testurl.contains("demoqa.com")) {
				extentTest.log(Status.FAIL, testurl+"is having incorrect domain");
				continue;
			}
			
			httpURLConnection = (HttpURLConnection)(new URL(testurl)).openConnection();
			httpURLConnection.setRequestMethod("HEAD");
			httpURLConnection.connect();
			int res = httpURLConnection.getResponseCode();
			
			if(res>=400) {
				extentTest.log(Status.FAIL, testurl+"it is Broken Link "+res);
			}
			else {
				extentTest.log(Status.PASS, testurl+"it Valid Link "+res);
			}
					
			
			List<WebElement> img = driver.findElements(By.xpath("//div[@class=\"col-12 mt-4 col-md-6 col-xl-7\"]//img"));
			Iterator<WebElement> itimg = img.iterator();
			
			while(itimg.hasNext()) {
				testurl = itimg.next().getAttribute("src");
				
				if(testurl==null || testurl.isEmpty()) {
					extentTest.log(Status.FAIL, testurl+"is not having anchor tag or it is empty");
					continue;
				}
				
				if(!testurl.contains("demoqa.com")) {
					extentTest.log(Status.FAIL, testurl+"is having incorrect domain");
					continue;
				}
				
				httpURLConnection = (HttpURLConnection)(new URL(testurl)).openConnection();
				httpURLConnection.setRequestMethod("HEAD");
				httpURLConnection.connect();
				int rescode = httpURLConnection.getResponseCode();
				
				if(rescode>=400) {
					extentTest.log(Status.FAIL, testurl+"it is Broken image Link "+rescode);
				}
				else {
					extentTest.log(Status.PASS, testurl+"it Valid image Link "+rescode);
				}
			
		}
		
	}

}
}

