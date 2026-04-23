package DataProviderPgm;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderBasicInteger {

	@Test(dataProvider="integerData")
	public void test(int n1, int n2, int n3) {
		System.out.println("n1="+n1 +" "+"n2="+n2 +" "+"n3="+n3);
	}
	
	@DataProvider(name = "integerData")
	public Object[][] getData() {
		
		return new Object[][] {{1,2,3},{3,4,5}};
	}
}
