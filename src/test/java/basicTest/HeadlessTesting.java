package basicTest;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.*;

/*Launch Chrome Browser
Open URL https://www.orangehrm.com/
Validate title should be "Your Store"
Close browser*/

public class HeadlessTesting {

	public static void main(String[] args) {
	
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--headless=new");
		
		WebDriver driver=new ChromeDriver(options);
				
		driver.get("https://www.orangehrm.com/");
		
		String actualTitle=driver.getTitle();
		
			
		if (actualTitle.equals("Human Resources Management Software | OrangeHRM HR Software")) {
			System.out.println("Test Passed");
		}else {
			System.out.println("Test Failed");
		}
		
		driver.quit();
		
		//driver.close();

	}

}
