package Day_4_DataProviders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider_Demo_1 {
	
	WebDriver driver;
	
	@BeforeClass
	void setup() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	
	@Test(dataProvider = "sampledataloginpage")
	public void sampledataloginpage(String username, String password) {
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("username");
		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("password");
		
			
	}
	
	@DataProvider(name="sampledataloginpage")
	public String[][] supplydata(){
		String[][] data= {{"krishna", "12345"}, {"krishn","123456"}};
			return data;
		}
		
  @AfterClass
   void quit() {
	  
  }
}
