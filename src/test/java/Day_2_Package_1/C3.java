package Day_2_Package_1;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class C3 {
	
	@Test
	public void pqr() {
		System.out.println("this is pqr from C3");
	}
	@BeforeSuite
	public void bs() {
		System.out.println("this is beforeSuite method ...");
	}
	
	@AfterSuite
	public void as() {
		System.out.println("This is aftersuite method....");
	}
}
