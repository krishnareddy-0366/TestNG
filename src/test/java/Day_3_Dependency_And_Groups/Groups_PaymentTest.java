package Day_3_Dependency_And_Groups;

import org.testng.annotations.Test;

public class Groups_PaymentTest {
	
	@Test(priority = 1, groups = {"sanity", "regression", })
	public void paymentRupees() {
		System.out.println("payment is rupees...");
	}
	
	@Test(priority = 2, groups = {"sanity", "regression", })
	public void paymentDollars() {
		System.out.println("payment in dollerds...");
	}

}
