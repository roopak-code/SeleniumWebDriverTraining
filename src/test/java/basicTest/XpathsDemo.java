package basicTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathsDemo {

	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.manage().window().maximize();
		
		// Xpath using single attribute
		
		driver.findElement(By.xpath("//input[@name='search']")).sendKeys("Macbook");
		
		// Xpath with multiple attributes
		
		driver.findElement(By.xpath("//*[@name='search'][@placeholder='Search']")).clear();
		
		//xpath with 'and', 'or' operators
		
		driver.findElement(By.xpath("//*[@name='search' and @placeholder='Search']")).sendKeys("Computer");
		
		driver.findElement(By.xpath("//*[@name='search' or @placeholder='search']")).clear();
		
		//xpath using inner text
		
		driver.findElement(By.xpath("//a[text()='Desktops']")).click();
		
		String text=driver.findElement(By.xpath("//h3[text()='Featured']")).getText();
		
		System.out.println(text);
		
		// Xpath using contains
		
		driver.findElement(By.xpath("//input[contains(@name,'sea')]")).sendKeys("MacBook");
		
		// Xpath using start-with
		driver.findElement(By.xpath("//input[starts-with(@name,'sea')]")).clear();
		
		// Chained Xpath
		driver.findElement(By.xpath("//div[@id='logo']/h1/a")).click();
		
		//driver.quit();
		

	}	

}
