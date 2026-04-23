package ListenerPgm;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerEx implements ITestListener {

	@Override
	public void onFinish(ITestContext Result) {
		System.out.println("All Test Cases Finish");
	}

	@Override
	public void onStart(ITestContext Result) {
		System.out.println("All Test Cases Started");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult Result) {

	}

	// When the test case get failed,this method is called.
	@Override
	public void onTestFailure(ITestResult Result) {
		System.out.println("The name of the test case failed is:" + Result.getName());
		;
	}

	// When the test case get Skipped,this method is called.
	@Override
	public void onTestSkipped(ITestResult Result) {
		System.out.println("The name of the test case Skipped is:" + Result.getName());
		;
	}

	// When the test case get Started,this method is called.
	@Override
	public void onTestStart(ITestResult Result) {
		System.out.println(Result.getName() + "test case started");
	}

	// When the test case get Success,this method is called.
	@Override
	public void onTestSuccess(ITestResult Result) {
		System.out.println("The name of the test case passed:" + Result.getName());
	}

}
