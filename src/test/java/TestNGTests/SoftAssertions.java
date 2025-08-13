package TestNGTests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertions {

	@Test
	void test() {

		SoftAssert sa = new SoftAssert();
		
		sa.assertEquals("xyz", "xyz");

		sa.assertNotEquals("123", 123);

		sa.assertTrue(false);

		sa.assertAll();
	}
}
