package basicTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AssignmentThree {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("https://dummy-tickets.com/buyticket");

		driver.manage().window().maximize();

		driver.findElement(By.xpath("//li[@class='nav-item']//a[text()='Both']")).click();
		

		driver.findElement(By.xpath(
				"//form[@id='both_oneway']//div[@class='col-sm-12 p-0 suggestion-container']//input[contains(@name,'source')]"))
				.sendKeys("HYD");
		driver.findElement(By.xpath("//ul[@class='suggestions-list']//li//div[text()='HYD']")).click();

		driver.findElement(By.xpath(
				"//form[@id='both_oneway']//div[@class='col-sm-12 p-0 suggestion-container']//input[contains(@name,'destination')]"))
				.sendKeys("BBI");
		driver.findElement(By.xpath("//ul[@class='suggestions-list']//li//div[text()='BBI']")).click();

		driver.findElement(By.xpath("//form[@id='both_oneway']//div[@class='col-sm-12 p-0']//input[@id='dp1749985309282']")).click();

		String year = "2026";
		String month = "February";
		String day = "27";

		WebElement yearDropDown = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));

		Select yearSelection = new Select(yearDropDown);
		
		yearSelection.selectByValue(year);
		
		WebElement monthDropDown = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));

		Select monthSelection = new Select(yearDropDown);
		
		monthSelection.selectByValue("1");
		
		
		
		

	}

}
