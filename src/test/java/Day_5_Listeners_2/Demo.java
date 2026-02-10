package Day_5_Listeners_2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Demo {
	
	WebDriver driver;

    @Test
	 public void tc() {		
		 driver= new ChromeDriver();
				driver.get("https://www.google.com/");
				driver.manage().window().maximize();
				Assert.assertEquals(driver.getTitle(), "oogle");			
			}
}
