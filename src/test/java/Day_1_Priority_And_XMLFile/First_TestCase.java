package Day_1_Priority_And_XMLFile;

import org.testng.annotations.Test;

/*
1.Open app
2.Login
3.Logout
*/


public class First_TestCase {
	
  @Test(priority = 1)
  public void Openapp() {
	  System.out.println("Opening application...");
  }
  
  @Test(priority = 2)
  public void Login() {
	  System.out.println("Login application...");
  }
  
  @Test(priority = 3)
  public void Logpout() {
	  System.out.println("Logout from application...");
  }
  
}


