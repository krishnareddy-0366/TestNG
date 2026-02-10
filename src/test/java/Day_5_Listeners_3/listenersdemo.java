    package Day_5_Listeners_3;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.google.common.io.Files;

public class listenersdemo implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(result.getName()+"Test start");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(result.getName()+"Test success");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		Object currentclass = result.getInstance();
		WebDriver driver= ((Demo)currentclass).driver;
		String path="C:\\Users\\G\\eclipse-workspace\\Z_MagneqSoft_TestNG\\HRMTest_1_Screenshot\\"+result.getName()+".png";
		TakesScreenshot ts= (TakesScreenshot) driver;
		File src=ts.getScreenshotAs(OutputType.FILE); 
		File dest = new File(path);
		try {
			Files.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
	}
}
