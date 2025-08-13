package basicTest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingCheckboxes {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

		driver.get("https://testautomationpractice.blogspot.com/");

		driver.manage().window().maximize();

		// Selecting single specific check box
		driver.findElement(By.xpath("//input[@value='sunday']")).click();
		// un-check
		driver.findElement(By.xpath("//input[@value='sunday']")).click();

		List<WebElement> days = driver
				.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));

		// Checking all
		for (int i = 0; i < days.size(); i++) {
			days.get(i).click();
		}

		// Un-checking all
		for (WebElement x : days) {

			x.click();
		}

		// Select last 3 check boxes

		for (int i = 4; i < days.size(); i++) {
			days.get(i).click();
		}

		// Select first 3 check boxes
		for (int i = 0; i < 3; i++) {
			days.get(i).click();
		}

		for (int i = 0; i < days.size(); i++) {

			if (days.get(i).isSelected()) {
				days.get(i).click();
			}
		}

	}

}
