package Day_9_1_Crossbroswer_Testing;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Crossbroswer_Test {
	
		public static WebDriver driver;
			public static void main(String[] args) throws IOException {
				//way-1 ====> using the main method
			/*	String browsername="edge";
				if(browsername.equalsIgnoreCase("Chrome")) {
					driver=new ChromeDriver();
				}
				else if(browsername.equalsIgnoreCase("Firefox")) {
					driver=new FirefoxDriver();
				}
				else if(browsername.equalsIgnoreCase("Edge")) {
					driver=new EdgeDriver();
				}
				driver.manage().window().maximize();
				driver.get("https://www.facebook.com/");*/
				
				
				
				
				
				//way-2 ===>using file
				Properties prop = new Properties();
				File f= new File("config.properties");
				FileInputStream fis = new FileInputStream(f);
				prop.load(fis);
				
				String browsername=prop.getProperty("browser");
				if(browsername.equalsIgnoreCase("Chrome")) {
					driver=new ChromeDriver();
				}
				else if(browsername.equalsIgnoreCase("Firefox")) {
					driver=new FirefoxDriver();
				}
				else if(browsername.equalsIgnoreCase("Edge")) {
					driver=new EdgeDriver();
				}
				driver.manage().window().maximize();
				driver.get("https://www.facebook.com/");
				
				
			}
}
				



				//way-3 ===> is done using xml file refer crossbrowsertesting demo1 and crossbrowsertesting.xml
				
				/*<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">

				<suite name="CrossBrowserSuite" parallel="tests" thread-count="3">

				    <test name="ChromeTest">
				        <parameter name="browser" value="chrome"/>
				        <classes>
				            <class name="Day_9_1_Crossbroswer_Testing.CrossBrowser_TestNG"/>
				        </classes>
				    </test>

				    <test name="FirefoxTest">
				        <parameter name="browser" value="firefox"/>
				        <classes>
				            <class name="Day_9_1_Crossbroswer_Testing.CrossBrowser_TestNG"/>
				        </classes>
				    </test>

				    <test name="EdgeTest">
				        <parameter name="browser" value="edge"/>
				        <classes>
				            <class name="Day_9_1_Crossbroswer_Testing.CrossBrowser_TestNG"/>
				        </classes>
				    </test>

				</suite> 
				
				
				
				
				
				
	package Day_9_1_Crossbroswer_Testing;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Parameters;
	import org.testng.annotations.Test;

public class CrossBrowser_TestNG {

    WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
    public void setup(String browser) {

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }

        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }

    @Test
    public void verifyTitle() {
        System.out.println("Title is: " + driver.getTitle());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}*/


			

		

