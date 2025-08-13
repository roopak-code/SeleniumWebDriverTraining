package basicTest;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		driver.manage().window().maximize();

		// Normal Alert with Ok Button
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();

		Thread.sleep(5000);

		Alert myAlert = driver.switchTo().alert();

		System.out.println(myAlert.getText());

		myAlert.accept();

		// Confirmation Alert with Ok & Cancel
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();

		Thread.sleep(5000);

		driver.switchTo().alert().accept(); // Close alert using OK button

		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();

		Thread.sleep(5000);

		driver.switchTo().alert().dismiss(); // Close alert using Cancel button
		
		//Prompt Alert - Input Box , Ok & Cancel
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		
		Alert prompt=driver.switchTo().alert();
		
		prompt.sendKeys("test");
		Thread.sleep(5000);
		prompt.accept();

	}

}
