package basicTest;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

import org.openqa.selenium.*;

public class GetMethods {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		//get() - opens the url in browser
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		
		//getTitle() - returns the title current web page
		System.out.println(driver.getTitle());
		
		// getCuurentUrl() - returns the url of the page
		System.out.println(driver.getCurrentUrl());
		
		//getPageSource() - returns source code
		System.out.println(driver.getPageSource());
		
		//getWindowHandle() - returns Id
		
		String windowId = driver.getWindowHandle();
		System.out.println(windowId);
		
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
		Set<String> multipleWindowIds=driver.getWindowHandles();
		
		System.out.println(multipleWindowIds);

	}

}
