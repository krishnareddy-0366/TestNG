package Day_2_Package_1;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class AllAnnotations {
	
	@BeforeSuite
	public void bs() {
		System.out.println("this is Before Suite");
	}
	@AfterSuite
	public void as() {
		System.out.println("This is aftet suite");
	}

	
	
	@BeforeTest
	public void bt() {
		System.out.println("this is Before Test");
	}
	@AfterTest
	public void at() {
		System.out.println("This is aftet test");
	}
	
	
	
	@BeforeClass
	public void bc() {
		System.out.println("this is Before Class");
	}
	@AfterClass
	public void ac() {
		System.out.println("This is aftet class");
	}
	
	
	
	@BeforeMethod
	public void bm() {
		System.out.println("this is Before method");
	}
	@AfterMethod
	public void am() {
		System.out.println("This is aftet method");
	}

}
