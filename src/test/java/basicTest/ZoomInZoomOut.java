package basicTest;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZoomInZoomOut {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();

		
		driver.get("https://demo.nopcommerce.com/");
		
		
		 //Thread.sleep(3000); driver.manage().window().minimize(); 
		 
		 Thread.sleep(3000);
		 driver.manage().window().maximize();
		 
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		Thread.sleep(3000);
		js.executeAsyncScript("document.body.style.zoom='50%'");
		Thread.sleep(3000);
		
		js.executeAsyncScript("document.body.style.zoom='80%'");
		

	}

}
