package AnnotationAttributes;

import org.testng.annotations.Test;

public class DependsOnMethodEx {
	
	@Test
	public void OpenBrowser() {
		System.out.println("Open Browser");
	}
	
	@Test(dependsOnMethods = "OpenBrowser")
	public void LaunchURL() {
		System.out.println("Launch URL");
	}
	
	@Test(dependsOnMethods = "LaunchURL")
	public void Login() {
		System.out.println("Login");
	}

}
