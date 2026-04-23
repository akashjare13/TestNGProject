package AnnotationAttributes;

import org.testng.annotations.Test;

public class TimeOutEx {

	@Test(timeOut = 4000)
	public void Test1() throws InterruptedException {
		Thread.sleep(2000);
		System.out.println("Test 1");
		//Thread.sleep(1000);
		System.out.println("Test 1 again");
	}
	
	@Test
	public void Test2() {
		System.out.println("Test 2");
	}
	
	@Test
	public void Test3() {
		System.out.println("Test 3");
	}
}
