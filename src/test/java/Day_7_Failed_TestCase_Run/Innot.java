package Day_7_Failed_TestCase_Run;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

//Way-2
public class Innot implements IAnnotationTransformer {

	@Override
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
		if(annotation.getRetryAnalyzerClass()==null)
			annotation.setRetryAnalyzer(RetryFailed.class);
		IAnnotationTransformer.super.transform(annotation, testClass, testConstructor, testMethod);
	}
	
	

}
//way -3 xml file