package TestNGTests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsDemo {
	
	@Test
	void testTitle() {
		String expected="Opencart";
		String actual="Opencart";
		
		/*
		 * if(expected.equals(actual)) { System.out.println("Test Passed"); }else {
		 * System.out.println("Test Failed"); }
		 */
		
		Assert.assertEquals(actual, expected);
	}

}
