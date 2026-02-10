package Day_5_Listeners_1;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.google.common.io.Files;

public class MyListeners_1 implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(result.getName()+" Test start");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(result.getName()+" Test Success");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println(result.getName()+" Test failure");
		
		
		Object currentclass =result.getInstance();
		
		 WebDriver driver=((OrangeHRMTest_1)currentclass).driver;
		 
		 TakesScreenshot ts = (TakesScreenshot) driver; 
		 
		 File src=ts.getScreenshotAs(OutputType.FILE);
		 File dest=new File("C:\\Users\\G\\eclipse-workspace\\Z_MagneqSoft_TestNG\\HRMTest_1_Screenshot\\Reddy.png");
		 
		 try {
			Files.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
