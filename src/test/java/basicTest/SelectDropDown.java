package basicTest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

		driver.get("https://testautomationpractice.blogspot.com/");

		driver.manage().window().maximize();
		
		WebElement countryDropdown=driver.findElement(By.xpath("//SELECT[@ID='country']"));
		
		Select country=new Select(countryDropdown);
		
		country.selectByVisibleText("Canada");
		Thread.sleep(3000);
		country.selectByIndex(0);
		Thread.sleep(3000);
		country.selectByValue("india");
		
		// Capture the options from the drop down
		
		List<WebElement> options=country.getOptions();
		
		System.out.println("Total number of options: "+options.size());
		
		//Printing the options
		
		for(int i=0; i<options.size(); i++) {
			String text=options.get(i).getText();
			System.out.println(text);
			
		}
		
		for(WebElement x:options) {
			System.out.println(x.getText());
		}
		
		
		

	}

}
