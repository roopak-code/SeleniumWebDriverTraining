package basicTest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo {

	static void selectFutureDate(WebDriver driver, String year, String month, String day) {
		while (true) {
			String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();

			String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			if (currentMonth.equals(month) && currentYear.equals(year)) {
				break;
			}

			driver.findElement(By.xpath("//span[text()='Next']")).click();
		}

		List<WebElement> dates = driver
				.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr/td//a"));

		for (WebElement x : dates) {

			if (x.getText().equals(day)) {

				x.click();
				break;
			}
		}

	}
	
	static void selectPastDate(WebDriver driver, String year, String month, String day) {
		while (true) {
			String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();

			String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			if (currentMonth.equals(month) && currentYear.equals(year)) {
				break;
			}

			driver.findElement(By.xpath("//span[text()='Prev']")).click();
		}

		List<WebElement> dates = driver
				.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr/td//a"));

		for (WebElement x : dates) {

			if (x.getText().equals(day)) {

				x.click();
				break;
			}
		}

	}

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

		driver.get("https://jqueryui.com/datepicker/");

		driver.manage().window().maximize();

		driver.switchTo().frame(0);

		// driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("06/18/2025");
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();

		selectFutureDate(driver, "2025", "December", "27");

		// driver.quit();

	}

}
