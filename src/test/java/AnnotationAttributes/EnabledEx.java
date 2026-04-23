package AnnotationAttributes;

import org.testng.annotations.Test;

public class EnabledEx {
	
	@Test(enabled = false)
	public void Test1() {
		System.out.println("Test 1");
	}
	@Test(enabled = true)
	public void Test2() {
		System.out.println("Test 2");
	}
	@Test
	public void Test3() {
		System.out.println("Test 3");
	}

}
