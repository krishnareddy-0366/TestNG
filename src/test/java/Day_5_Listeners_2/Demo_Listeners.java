package Day_5_Listeners_2;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.google.common.io.Files;


public class Demo_Listeners implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(result.getName()+" Test start"); 
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(result.getName()+" Test sucess");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println(result.getName()+" Test Failure");
		
		
		Object currentclass =result.getInstance();
		
		 WebDriver driver=((Demo)currentclass).driver;
		 
		 TakesScreenshot ts = (TakesScreenshot) driver; 	 
		 File src=ts.getScreenshotAs(OutputType.FILE);
		 File dest=new File("C:\\Users\\G\\eclipse-workspace\\Hyd_Automation_TestNG\\Screenshot\\krishna.png");
		 
		 try {
			Files.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 	
			
	}
		 
  }



