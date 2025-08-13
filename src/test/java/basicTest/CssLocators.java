package basicTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssLocators {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver(); //Opens Chrome browser
		driver.get("https://demo.nopcommerce.com/"); // Open site
		driver.manage().window().maximize();// Maximizes the browser window
		
		//CSS Selector using tag & id, tag#id or #id
		driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("T-shirts");
		
		// Using tag & class, tag.className
		driver.findElement(By.cssSelector("input.search-box-text")).clear();
		
		// Using tag & attribute, tag[attribute='value']
		driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("Computers");
		
		// Using tag, class & attribute
		driver.findElement(By.cssSelector("input.search-box-text[placeholder='Search store']")).clear();

	}

}
