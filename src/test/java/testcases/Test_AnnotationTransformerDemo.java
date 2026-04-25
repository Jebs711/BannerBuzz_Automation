package testcases;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.HomePage;
import utility.LoggerUtility;


public class Test_AnnotationTransformerDemo extends BaseClass {
	
	private static final Logger log = LoggerUtility.getLogger(Test_AnnotationTransformerDemo.class);

	@Test
	public void demoTest() {
		
		log.info("This is IAnnotationTransformer Demo Test");
		Assert.assertTrue(false, "Condition Failed Intentionally.");
	}

}
