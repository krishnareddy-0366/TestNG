package Day_1_Priority_And_XMLFile;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

  /*
   1.Open Application
   2.Test logo presence
   3.Login
   4.Close
  */

// -5 -4 -3 -2 -1 0 1 2 3 4 5

public class OrangeHRMTest {
	
	WebDriver driver;
	
  @Test(priority =1 )
  public void Openapp() 
  {
	   driver=new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  driver.manage().window().maximize();
  }
  
  @Test(priority =2 )
  public void  Testlogo() throws InterruptedException 
  {
	  Thread.sleep(5000);
	  boolean status = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
	  System.out.println("logo displayed.."+status);  
  }
  
  @Test(priority =3 )
  public void Login() 
  {
	  driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
	  driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
	  driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();	  
  }
  
  @Test(priority =4 )
  public void Logout() 
  {
	  driver.close();
  }
  
}

//Automatic xml
//after converting testNG xml file --->Run the XML File --->Re-fresh the project----> see the result --->click on test-output-->go to emailable-report.html (or) index.html


/*
-->Single teste cases (Or) Class

	<suite name="Suite">
	  <test thread-count="5" name="Test">
	    <classes>
	      <class name="Priority_And_XMLFile.OrangeHRMTest"/>
	    </classes>
	  </test> <!-- Test -->
	</suite> <!-- Suite -->

-->Multiple teste cases (Or) Class

	<suite name="Suite">
	  <test thread-count="5" name="Test">
	    <classes>
	      <class name="Priority_And_XMLFile.OrangeHRMTest"/>
	      <class name="Priority_And_XMLFile.First_Testcase"/>
	    </classes>
	  </test> <!-- Test -->
	</suite> <!-- Suite --> */

