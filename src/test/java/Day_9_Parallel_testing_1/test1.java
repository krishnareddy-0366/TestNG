package Day_9_Parallel_testing_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class test1 {
	public WebDriver driver;
	
	@Test
	public void tc() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
	}

}
