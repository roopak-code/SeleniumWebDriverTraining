package basicTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoublwClickAction {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");

		driver.manage().window().maximize();
		
		driver.switchTo().frame("iframeResult");
		
		WebElement field1=driver.findElement(By.xpath("//input[@id='field1']"));
		
		WebElement field2=driver.findElement(By.xpath("//input[@id='field2']"));
		
		WebElement button=driver.findElement(By.xpath("//button[text()='Copy Text']"));
		
		field1.clear();
		
		field1.sendKeys("Welcome");
		
		Actions act=new Actions(driver);
		
		act.doubleClick(button).perform();
		
		String text=field2.getAttribute("value");
		
		if (text.equals("Welcome")) {
			System.out.println("Text copied....");
		}else {
			System.out.println("Text not copied properly....");
		}
		
		

	}

}
