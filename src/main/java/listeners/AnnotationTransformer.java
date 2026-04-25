package listeners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

public class AnnotationTransformer implements IAnnotationTransformer{
	
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
		
		String retryEnabledFromCLI = System.getProperty("retry");
		
		if(Boolean.parseBoolean(retryEnabledFromCLI)) {
			annotation.setRetryAnalyzer(RetryAnalyzer.class);
		}
			
	}

}
