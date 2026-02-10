package Day_3_Dependency_And_Groups;

import org.testng.annotations.Test;

public class Groups_SignupTest {
	@Test(priority = 1, groups = {"regression"})
	public void signupbyemail() {
		System.out.println("this is signup by email....");
	}
	
	
	@Test(priority = 2, groups = {"regression"})
	public void signupbyfacebook() {
		System.out.println("this is signup by facebook....");
	}
	
	@Test(priority = 3, groups = {"regression"})
	public void signupbytwitter() {
		System.out.println("this is signup by twitter...");
	}

}
