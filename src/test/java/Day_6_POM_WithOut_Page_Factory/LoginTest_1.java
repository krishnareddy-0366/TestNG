package Day_6_POM_WithOut_Page_Factory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;



public class LoginTest_1 {

	WebDriver driver;
	
	@BeforeClass
	public void setup() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	}
	
	@Test
	public void testLogin() {
		
		LoginPage_1 lp= new LoginPage_1(driver);
		lp.setUserName("Admin");
		lp.setPassword("admin123");
		lp.clickLogin();
	}
	
	@AfterClass
	public void teardown() {
		driver.quit();
	}
	
}
