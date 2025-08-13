package TestNGTests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BeforeAndAfterClass {
	
	@BeforeClass
	void login() {
		System.out.println("This is Login....");
	}
	
	@Test(priority=1)
	void search() {
		System.out.println("This is search...");
	}
	
	@Test(priority=2)
	void advSearch() {
		System.out.println("This is advanced search...");
	}
	
	@AfterClass
	void logout() {
		System.out.println("This is logout....");
	}

}
