package Day_9_Parallel_testing_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class test2 {
public WebDriver driver;

@Test
public void tc() {
	driver= new FirefoxDriver();
	driver.get("https://instagram.com");
   }
}
