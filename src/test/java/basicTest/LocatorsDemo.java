package basicTest;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.util.List;

import org.openqa.selenium.*;

public class LocatorsDemo {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.name("search")).sendKeys("Mac");
		boolean logoStatus=driver.findElement(By.id("logo")).isDisplayed();
		
		System.out.println(logoStatus);
		
		driver.findElement(By.linkText("Tablets")).click();
		
		driver.findElement(By.partialLinkText("Laptops ")).click();
		
		List<WebElement> headerLinks=driver.findElements(By.className("dropdown"));
		System.out.println(headerLinks.size());
		
		List<WebElement> linkUsingTags=driver.findElements(By.tagName("a"));
		
		System.out.println(linkUsingTags.size());
			
		}
		

	}


