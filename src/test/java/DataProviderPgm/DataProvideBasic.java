package DataProviderPgm;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvideBasic {
	
	@Test(dataProvider = "data")
	public void test(String data) {
		System.out.println(data);
	}
	
	@DataProvider(name ="data")
	public Object[] getData() {
		return new Object[] {"abc","test","java"};
		
	}
 
}
