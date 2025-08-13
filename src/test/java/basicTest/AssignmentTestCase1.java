package basicTest;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AssignmentTestCase1 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

		driver.get("https://blazedemo.com/");

		driver.manage().window().maximize();

		// Choosing departure & destination and clicking on find flights

		WebElement departure = driver.findElement(By.xpath("//select[@name='fromPort']"));
		Select departureCity = new Select(departure);
		departureCity.selectByValue("Paris");
		WebElement destination = driver.findElement(By.xpath("//select[@name='toPort']"));
		Select destinationCity = new Select(destination);
		destinationCity.selectByValue("Rome");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		// Fetching the prices and sorting
		List<String> priceList=new ArrayList();
		int rows=driver.findElements(By.xpath("//table[@class='table']//tr")).size();
		
		for (int r=1; r<=rows-1; r++) {
			
			String prices=driver.findElement(By.xpath("//table[@class='table']//tr["+r+"]//td[6]")).getText();
			priceList.add(prices);
		}
		System.out.println(priceList);
		Collections.sort(priceList);
		System.out.println(priceList);
		String lowestPrice=priceList.get(0);
		System.out.println("Lowest Price: "+lowestPrice);
		
		for (int r = 1; r <= rows-1; r++) {
			String prices = driver.findElement(By.xpath("//table[@class='table']//tr["+r+"]//td[6]"))
					.getText();
			if (prices.equals(lowestPrice)) {
				WebElement button=driver.findElement(By.xpath("//table[@class='table']//tr["+r+"]//td[1]//input[@type='submit']"));
				button.click();
				break;
			}
		}
		
		// Filling the details and clicking on purchase flight
		driver.findElement(By.id("inputName")).sendKeys("Test Name");
		driver.findElement(By.id("address")).sendKeys("Test Address");
		driver.findElement(By.id("city")).sendKeys("Test City");
		driver.findElement(By.id("state")).sendKeys("Test State");
		driver.findElement(By.id("zipCode")).sendKeys("123654");
		
		WebElement type=driver.findElement(By.xpath("//select[@name='cardType']"));
		
		Select cardType=new Select(type);
		cardType.selectByValue("amex");
		
		driver.findElement(By.id("creditCardNumber")).sendKeys("1456 2568 4589 5684");
		driver.findElement(By.id("creditCardMonth")).sendKeys("12");
		driver.findElement(By.id("creditCardYear")).sendKeys("2025");
		driver.findElement(By.id("nameOnCard")).sendKeys("Test Name");
		driver.findElement(By.id("rememberMe")).click();
		
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		String text=driver.findElement(By.tagName("h1")).getText();
		
		String expectedText="Thank you for your purchase today!";
		
		System.out.println(text.equals(expectedText));
		
		driver.quit();
		
	}

}
