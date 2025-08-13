package TestNGTests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class C1 {
	
	@Test
	void xyz() {
		System.out.println("This is test xyz from C1.....");
	}
	
	@AfterTest
	void at() {
		System.out.println("This is after test method from c1...");
	}


}
