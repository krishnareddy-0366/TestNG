package Day_2_Package_2;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft_Vs_Hard_Assertions {
	
	public void test_hardassertion()
	{
		System.out.println("testing...");
		System.out.println("testing...");
		
		Assert.assertEquals(1, 2);//hard assertion
		
		System.out.println("testing...");
		System.out.println("testing...");
	}
	
	
	
	
	@Test
	public void test_softaseertion() {
		
		System.out.println("testing...");
		System.out.println("testing...");
		
		SoftAssert sa= new SoftAssert();
		
		sa.assertEquals(1, 2);//soft assertion
		
		System.out.println("testing...");
		System.out.println("testing...");
		
		sa.assertAll();//mandatory		
	}

}
//Note:SoftAssert is a Class