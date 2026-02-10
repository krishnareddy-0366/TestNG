package Day_6_POM_WithOut_Page_Factory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

  //WITHOT USING PAGEFACTORY

public class LoginPage_1 {
	
   WebDriver driver;
	
	//Constructor
	
	public LoginPage_1(WebDriver driver)
	{
		this.driver=driver;
	}
	
	//Locators
	
	By txt_username_loc1 = By.xpath("//input[@placeholder='Username']");
	By txt_password_loc2 = By.xpath("//input[@placeholder='Password']");
	By txt_login_loc3 = By.xpath("//button[normalize-space()='Login']");
	
	//Action Methods
	
	public void setUserName(String user)
	{
		driver.findElement(txt_username_loc1).sendKeys(user);
	}
	
	public void setPassword(String pwd)
	{
		driver.findElement(txt_password_loc2).sendKeys(pwd);
	}
	
	public void clickLogin()
	{
		driver.findElement(txt_login_loc3).click();
	}
}


