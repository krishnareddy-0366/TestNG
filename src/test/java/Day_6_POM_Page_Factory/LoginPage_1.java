package Day_6_POM_Page_Factory;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

  //PAGE-FACTORE ----> Most of the people are using this process

public class LoginPage_1 {

	WebDriver driver;
	
	//Constructor
	
	LoginPage_1(WebDriver driver)
	{
		this.driver=driver;		
		PageFactory.initElements(driver, this); //Mandatory
	}
	
	//Locators
	
	@FindBy(xpath = "//input[@placeholder='Username']")//(OR) @FindBy(how=How.XPATH, using="//input[@placeholder='Username']")
	WebElement txt_username;
	
	@FindBy(xpath = "//input[@placeholder='Password']") 
	WebElement Txt_password;
	
	@FindBy(xpath = "//button[normalize-space()='Login']")
	WebElement btn_login;
	
	@FindBy(tagName="a")
	List<WebElement> links;
	
	//Action Methods
	
	public void setUsername(String user) 
	{
		txt_username.sendKeys(user);
	}
	
	public void setPassword(String pwd) 
	{
		Txt_password.sendKeys(pwd);
	}
	
	public void clickLogin() 
	{
		btn_login.click();
	}
 }
