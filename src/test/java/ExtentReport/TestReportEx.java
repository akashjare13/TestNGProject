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

public class TestReportEx extends ReportGenerator {
	
	@Test
	public void TestResult() throws MalformedURLException, IOException {
		et=ext.createTest("Testing the data");
		HttpURLConnection htp = null;
		String testurl ="";
		List<WebElement> sel = driver.findElements(By.tagName("a"));
		Iterator<WebElement> iter= sel.iterator();
		
		while(iter.hasNext()) {
			testurl= iter.next().getAttribute("href");
			
			if(testurl==null || testurl.isEmpty()) {
				et.log(Status.FAIL, testurl+"is not having anchor tag or it is empty");
				continue;
			}
			
			//Domain Test
			if(!testurl.startsWith(url)) {
				et.log(Status.FAIL, testurl+"is having incorrect domain");
			}
			
			htp = (HttpURLConnection)(new URL(testurl)).openConnection();
			htp.setRequestMethod("HEAD");
			htp.connect();
			int res = htp.getResponseCode();
			
			if(res>=400) {
				et.log(Status.FAIL, testurl+"it is Broken Link");
			}
			else {
				et.log(Status.PASS, testurl+"it is valid Link");
			}
			
			
		}
	}

}
