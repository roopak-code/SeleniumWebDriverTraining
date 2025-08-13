package TestNGTests;

import org.testng.annotations.Test;

public class SampleTest {

	@Test(priority=1)
	void openApp() {
		System.out.println("Opening Application.....");
	}

	@Test(priority=0)
	void login() {
		System.out.println("Login to Application....");
	}

	@Test(priority=-3)
	void logout() {
		System.out.println("Logout from Application");
	}

}
