package Day_3_Dependency_And_Groups;

import org.testng.annotations.Test;

  public class Groups_LoginTest {
	  
	@Test(priority = 1, groups = {"sanity"})
	public void loginByEmail() {
		System.out.println("this is login by email...");
	}
	
	
	@Test(priority = 2, groups = {"sanity"})
	public void loginByfacebook() {
		System.out.println("this is login by facebook..");
	}
	
	
	@Test(priority = 3, groups = {"sanity"})
	public void loginBytwitter() {
		System.out.println("this is loin by twitter..");
	}
}
