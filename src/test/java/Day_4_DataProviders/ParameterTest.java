package Day_4_DataProviders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterTest {

WebDriver driver;
	
	@BeforeClass
	@Parameters({"broswer","url"})
	void setup(String br,String url ) throws InterruptedException
	{
		switch(br.toLowerCase())  //toLowerCase() why use this in xml and this calss some time we write capital and samlla letters
		{
		case "chrome": driver=new ChromeDriver(); break;
		case "edge": driver=new EdgeDriver(); break;
		case "firefox":driver=new FirefoxDriver();break;
		default: System.out.println("invalid broswer");return;
		}
	
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");//driver.get(Url); we yu want pass url you can pass (or) we cam leave it
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
	}
	
	
	@Test(priority = 1)
	void testLogo() {
		boolean status= driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		Assert.assertEquals(status, true);		
	}
	
	
	@Test(priority = 2)
	void testHomePageTitle() {
		Assert.assertEquals(driver.getTitle(),"OrangeHRM");	
	}
	
	
	@Test(priority = 3)
	void URL() {
		Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/auth/log");
	}

	
	@AfterClass
	void tearDown() {
		driver.quit();
	}
}


