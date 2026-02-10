package Day_2_Package_2;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertions_Demo {
	@Test
	public void TestTitle() {
		
		
		String exp_title="Opencart";
		String act_title="Opencart";
		
		
		//FIRST WAY
		
		/*if(exp_title.equals(act_title))
		{
			System.out.println("Test passed");
		}
		else
		{
			System.out.println("test failed");
		}	
		
	}*/
		
	
		//SECOND WAY
		//Assert.assertEquals(exp_title, act_title);
		
		
		
		
		//THIRD WAY
		if(exp_title.equals(act_title))
		{
			System.out.println("Test passed");
			Assert.assertTrue(true);
		}
		else
		{
			System.out.println("test failed");
			Assert.assertFalse(false);
		}			
	}
	
}
 

