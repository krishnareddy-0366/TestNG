package Day_2_Annotations_Hard_SoftAssertions;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

  /*
   TC2:
    1.Login--->@BeforeClass
    2.search----->@Test
    3.Adv Search->@Test
    4.Logout--->@AfterClass
  */

public class AnnotationsDemo_2 {

	@BeforeClass
	  public void Login() {
		  System.out.println("This is login..");
	  }
	
	 @AfterClass
	  public void Logout() {
		  System.out.println("This is logout");
	  }

	  @Test(priority = 1)
	  public void Search() {
		  System.out.println("This is search...");
	  }
	  
	  @Test(priority = 2)
	  public void AdvancedSearch() {
		  System.out.println("this is advancedsearch");
	  }
}

/*
 Before Method
After Method

Before Classes
After Classes
            |------
Before Test
After Test

Before Suite
After Suite
*/
