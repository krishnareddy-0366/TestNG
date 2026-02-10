package Day_2_Package_2;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Hard_Assertions {
	@Test
	public void test() {
		
		//Assert.assertEquals("XYZ", "XYZ");
		//Assert.assertEquals(123, 456);
		
		//Assert.assertEquals("abc", 123);
		//Assert.assertEquals("123", 123);
		
		
		Assert.assertNotEquals(123, 123); //failed
		Assert.assertNotEquals(123, 123); //passed
		
		Assert.assertTrue(true);//passed
		Assert.assertFalse(false);//failed
		
		
		Assert.assertTrue(1==2);//failed
		Assert.assertTrue(1==1);//passed
		
		
		Assert.assertFalse(1==2);//passed
		Assert.assertFalse(1==1);//failed
	}

}

//Note: Mostly we use this Hard-Assertions
