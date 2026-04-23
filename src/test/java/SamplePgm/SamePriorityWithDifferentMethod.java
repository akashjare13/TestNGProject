package SamplePgm;

import org.testng.annotations.Test;

public class SamePriorityWithDifferentMethod {

	@Test(priority=1)
	public void DMethod() {
		System.out.println("D Method");
	}
	
	@Test(priority=3)
	public void BMethod() {
		System.out.println("B Method");
	}
	
	@Test(priority=4)
	public void aMethod() {
		System.out.println("a Method");
	}
	
	@Test(priority=4)
	public void CMethod() {
		System.out.println("C Method");
	}
	
	@Test(priority=4)
	public void AMethod() {
		System.out.println("A Method");
	}
	
}
