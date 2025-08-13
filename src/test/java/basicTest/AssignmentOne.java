package basicTest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentOne {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

		driver.get("https://testautomationpractice.blogspot.com/");

		driver.manage().window().maximize();

		driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("Selenium");

		driver.findElement(By.xpath("//input[@type='submit']")).click();

		List<WebElement> links = driver.findElements(By.xpath("//a[@target='_blank']']"));

		System.out.println("Number of Links: " + links.size());

//		for (int i = 0; i < links.size(); i++) {
//
//			WebElement z = links.get(i);
//
//			z.click();
//		}
		
		for (WebElement x:links) {
			x.click();
		}

	}

}
