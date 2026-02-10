package Day_4_DataProviders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider_Demo {
	
WebDriver driver;
	
	@BeforeClass
	void setup() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		

}
	//single data provider
	@Test (dataProvider = "dp")
	void testLogin(String email,String pwd) throws InterruptedException
	   {
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("email");
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("pwd");
		 //driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("pavannol@gmail.com");
		 //driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("test@123");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		Thread.sleep(2000);
		boolean status = driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='My Account']")).isDisplayed();
		if(status==true)
		{
			driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).click();
			Assert.assertTrue(true);
		}
		else
		{
			Assert.fail();
		}
		
		
	}

	@AfterClass
	void tearDown() {
		driver.close();
	}
	
	
	
	
	
	//Multiple dataProvider
	@DataProvider(name="dp", indices= {0,1})   //indices is {0,1}----is execute only two rows
	Object[][] loginData() {                    //String [][] loginData()
		
		Object data[][]= {
				{"abc@gmail.com","test123"},
				{"xyz@gmail.com","test023"},
				{"kittu@gmail.com","test123"},
				{"pavanol@gmail.com","test@123"}
		};
		return data;	
	}
	
	
	
	@DataProvider(name="dp1", indices= {0,1,2})
	Object[][] loginData1() {                      ////String [][] loginData1() it will select 3 rows
		
		Object data[][]= {
				{"abc@gmail.com","test123"},
				{"xyz@gmail.com","test023"},
				{"kittu@gmail.com","test123"},
				{"pavanol@gmail.com","test@123"}
		};
		return data;		
	}
}


   //In Real time we can use Excel
   //when we do Web-Testing data will maintain property file and excel file

