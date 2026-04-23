package AnnotationAttributes;

import org.testng.annotations.Test;

public class GroupsEx {
	
	
	@Test(groups = {"Mobile"})
	public void vivo() {
		
		System.out.println("Vivo Mobile");
	}
	
	
	@Test(groups = {"Mobile"})
	public void Oppo() {
		System.out.println("Oppo Mobile");
	}
	
	@Test(groups = {"Laptop"})
	public void Dell() {
		System.out.println("Dell laptop");
	}
	
	@Test(groups = {"Laptop"})
	public void Hp() {
		System.out.println("HP laptop");
	}
	

	@Test(groups = {"Laptop", "Mobile"})
	public void mac() {
		System.out.println("Mac laptop and mobile");
	}
	

}
