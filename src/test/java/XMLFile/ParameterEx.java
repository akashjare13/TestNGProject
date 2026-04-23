package XMLFile;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class ParameterEx {
	
	@Parameters({"a", "b"})
	@Test
	public void addition(int c, int d) {
		int sum = c + d;
		System.out.println(sum);
	}
	
	@Parameters({"x","y"})
	@Test
	public void subtraction(int c, int d) {
		int sub = c - d;
		System.out.println(sub);
	}
	
	

}
