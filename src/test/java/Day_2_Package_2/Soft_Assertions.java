package Day_2_Package_2;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft_Assertions {

SoftAssert sa;
	
	@Test
	public void Test_SoftAssertion() {
		
		System.out.println("Testing.....");
		System.out.println("Testing.....");
		
		 sa = new SoftAssert();
		sa.assertEquals(1, 2);
		
		System.out.println("Testing.....");
		System.out.println("Testing.....");
		
		sa.assertAll(); //Mandatory	
	} 
 }
