package basicTest;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindows {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		Set<String> WindowIds=driver.getWindowHandles();
		
		// Approach 1
		List<String> Ids=new ArrayList(WindowIds);
		
		String parentId=Ids.get(0);
		String childId=Ids.get(1);
		
		System.out.println(driver.getTitle());
		
		// Switch to Child window
		
		driver.switchTo().window(childId);
		
		System.out.println(driver.getTitle());
		
		driver.switchTo().window(parentId);
		
		System.out.println(driver.getTitle());
		

	}

}
