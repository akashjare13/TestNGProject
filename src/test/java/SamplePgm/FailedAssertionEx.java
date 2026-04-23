package SamplePgm;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FailedAssertionEx {
	@Test
	public void testone() {
		int a = 10, b = 5;
		boolean c = a < b;
		Assert.assertTrue(c, "Assert Failed as the actual condition is false");

	}
	
	@Test
	public void testtwo() {
		int a = 10, b = 5;
		boolean c = a > b;
		Assert.assertFalse(c, "Assert Failed as the actual condition is true");
	}
	
	
	@Test
	public void testthree() {
		String s1 = null;
		Assert.assertNotNull(s1, "Assert Failed as the actual condition is null");
	}

	@Test
	public void testfour() {
		String s1 = "Test";
		Assert.assertNull(s1, "Assert Failed as the actual condition is not null" );
	}
	
	@Test
	public void testfive() {
		String s1 = "Testing";
		String s2 = "Testin";
		Assert.assertEquals(s1, s2,"Assert Failed as the two string is not equal");
	}
	
	@Test
	public void testsix() {
		String s1="Testing";
		String s2 = "Testing";
		Assert.assertNotEquals(s1, s2, "Assert Failed as the two string is equal");
	}
	
	
}
