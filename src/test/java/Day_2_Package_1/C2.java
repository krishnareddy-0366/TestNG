package Day_2_Package_1;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class C2 {
	
	@Test
	public void xyz() {
		System.out.println("This is xyz from C2..");
	}
	
	@AfterTest
	public void at() {
		System.out.println("This is AfterTest Method..");
	}
}



/*
 Before Test
After Test



<suite name="Suite">
<test thread-count="5" name="Test">
  <classes>
    <class name="Day_2_Package.C1"/>
  </classes>
</test> <!-- Test -->

<test thread-count="5" name="Test2">
  <classes>
    <class name="Day_2_Package.C2"/>
  </classes>
</test> <!-- Test -->

</suite> <!-- Suite -->*/