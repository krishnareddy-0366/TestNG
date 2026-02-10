package Day_2_Annotations_Hard_SoftAssertions;

  /*
  TC1
   1.Login--->@BeforeMethod
   2.search----->@Test
   3.Logout-------->@AfterMethod
   4.Login
   5.Adv Search------->@Test
   6.Logout
  */

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationsDemo_1 {
	
 @BeforeMethod
 public void Login() {
	  System.out.println("This is login..");
 }
 
 @Test(priority = 1)
 public void Search() {
	  System.out.println("This is search...");
 }
 
 @Test(priority = 2)
 public void AdvancedSearch() {
	  System.out.println("this is advanced search");
 }
 
 @AfterMethod
 public void Logout() {
	  System.out.println("This is logout");
 }
}


