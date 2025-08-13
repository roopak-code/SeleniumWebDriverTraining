package basicTest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

		driver.get("https://testautomationpractice.blogspot.com/");

		driver.manage().window().maximize();

		// Find Total Number of rows

		List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));

		System.out.println("Number of rows: " + rows.size());

		// Find Total number of columns
		List<WebElement> columns = driver.findElements(By.xpath("//table[@name='BookTable']//th"));

		System.out.println("Number of columns: " + columns.size());

		// Read data from specific row and column

		String bookName = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();

		System.out.println(bookName);

		// Read data from all rows & columns

		for (int r = 2; r <= rows.size(); r++) {

			for (int c = 1; c <= columns.size(); c++) {

				String values = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]//td[" + c + "]"))
						.getText();
				System.out.print(values + "\t");

			}
			System.out.println();

		}

		// Fetch book names where author name is Mukesh

		for (int r = 2; r <= rows.size(); r++) {

			String authorNames = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]//td[2]"))
					.getText();

			if (authorNames.equals("Mukesh")) {
				bookName = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]//td[1]")).getText();
				System.out.println(bookName + "\t" + authorNames);
			}
		}

		// Find Total price of all the books

		int total = 0;
		for (int r = 2; r <= rows.size(); r++) {

			String price = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]//td[4]"))
					.getText();
			total=total+Integer.parseInt(price);
		}
		
		System.out.println(total);

		driver.quit();

	}

}
