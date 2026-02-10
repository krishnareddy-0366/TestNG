 package Day_5_Listeners_3;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Demo {
	
	public WebDriver driver;
	
	@Test
	public void test1() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com");
		Assert.assertEquals(driver.getTitle(), "oogle");
	
	}
	
	@Test
	public void test2() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.instagram.com");
		Assert.assertEquals(driver.getTitle(), "oogle");
	
	}
	@Test
	public void test3() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com");
		Assert.assertEquals(driver.getTitle(), "oogle");
	
	}

}
