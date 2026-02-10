package Day_7_Failed_TestCase_Run;

import org.testng.IRetryAnalyzer;
import org.testng.ITestListener;
import org.testng.ITestResult;

//Way-1
public class RetryFailed implements IRetryAnalyzer {
	private int retrycount=0;
	private int retrymaxcount=3; //execute 3 times


	@Override
	public boolean retry(ITestResult result) {
		if(retrycount<retrymaxcount) {
			retrycount++;
			return true;			
		}
		return false;
	}

}
//how to re run failed test cases?

//Retryanalizer-whatever test case are failed these test case are analize