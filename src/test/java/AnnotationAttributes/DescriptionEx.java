package AnnotationAttributes;

import org.testng.annotations.Test;

public class DescriptionEx {

	@Test(description = "Test Case 1")
	public void Test1() {
		System.out.println("This is sample test case Test1");
	}
	
	@Test(description = "Test Case 2")
	public void Test2() {
		System.out.println("This is sample test case Test2");
	}
	
	@Test
	public void Test3() {
		System.out.println("This is sample test case Test3");
	}
}
