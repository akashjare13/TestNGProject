package SamplePgm;


import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationEx {
	
	@BeforeSuite
	public void BeforeSuiteEx() {
		System.out.println("Before Suite Ex");
	}
	
	@BeforeTest
	public void BeforeTestEx() {
		System.out.println("Before Test Ex");
	}
	
	@BeforeClass
	public void BeforeClassEx() {
		System.out.println("Before Class Ex");
	}
	
	@BeforeMethod
	public void BeforMethodEx() {
		System.out.println("Befor Method Ex");
	}
	
	@Test
	
	public void test1() {
		System.out.println("Test Ex1");
	}
	
	@AfterMethod
	public void AfterMethodEx() {
		System.out.println("After Method Ex");
	}
	
	@AfterClass
	public void AfterClassEx() {
		System.out.println("After Class Ex");
	}
	
	@AfterTest
	public void AfterTestEx() {
		System.out.println("After Test Ex");
	}

	@Test
	public void test2() {
		System.out.println("Test Ex2");
	}
	
	@AfterSuite
	public void AfterSuiteEx() {
		System.out.println("After Suite Ex");
	}
	
	

}
