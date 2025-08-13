package TestNGTests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DependencyMethods {
	
	
	@Test(priority=1)
	void openApp() {
		System.out.println("This is Login....");
		Assert.assertTrue(true);
	}
	
	@Test(priority=2,dependsOnMethods= {"openApp"})
	void login() {
		System.out.println("This is Login....");
		Assert.assertTrue(false);
	}
	
	@Test(priority=3,dependsOnMethods= {"login"})
	void search() {
		System.out.println("This is search...");
		Assert.assertTrue(true);
	}
	
	@Test(priority=4,dependsOnMethods= {"login","search"})
	void advSearch() {
		System.out.println("This is advanced search...");
		Assert.assertTrue(true);
	}
	
	@Test(priority=5,dependsOnMethods= {"login"})
	void logout() {
		System.out.println("This is logout....");
		Assert.assertTrue(true);
	}


}
