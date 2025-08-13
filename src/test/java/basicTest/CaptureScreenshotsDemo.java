package basicTest;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenshotsDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://demo.nopcommerce.com/");

		driver.manage().window().maximize();

		TakesScreenshot ts = (TakesScreenshot) driver;

		// Capturing full page screenshot
		File sourceFile = ts.getScreenshotAs(OutputType.FILE);
		// File targetFile=new
		// File("C:\\Users\\Roopak_Surisetty\\JavaTraining\\SeleniumWebDriverTraining\\screenshots\\fullPage.png");
		File targetFile = new File(System.getProperty("user.dir") + "\\screenshots\\fullPage.png");
		sourceFile.renameTo(targetFile); // copy source file to target file

		// capture the screenshot of specific section

		WebElement featureProductsSection = driver
				.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']"));

		File source = featureProductsSection.getScreenshotAs(OutputType.FILE);
		File target = new File(System.getProperty("user.dir") + "\\screenshots\\sectionPage.png");
		source.renameTo(target);

		// capture the screenshot of specific section

		WebElement specificElement = driver
				.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));

		File sourceElement = specificElement.getScreenshotAs(OutputType.FILE);
		File targetElement = new File(System.getProperty("user.dir") + "\\screenshots\\element.png");
		sourceElement.renameTo(targetElement);

		driver.quit();

	}

}
