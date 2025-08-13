package TestNGTests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class C2 {
	
	@Test
	void abc() {
		System.out.println("This is test abc from C2.....");
	}
	
	@BeforeTest
	void bt() {
		System.out.println("This is before test method from c2...");
	}

}
