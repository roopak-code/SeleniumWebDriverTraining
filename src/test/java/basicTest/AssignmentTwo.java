package basicTest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AssignmentTwo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

		driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");

		driver.manage().window().maximize();

		WebElement countryDropdown = driver.findElement(By.xpath("//select[@name='country']"));
		
		Select countries=new Select(countryDropdown);
		
		List<WebElement> options=countries.getOptions();
		
		System.out.println(options.size());
		
		for (WebElement x:options) {
			System.out.println(x.getText());
		}
		
		countries.selectByValue("4");
		
		
	}

}
