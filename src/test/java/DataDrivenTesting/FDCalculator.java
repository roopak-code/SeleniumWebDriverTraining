package DataDrivenTesting;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FDCalculator {

	public static void main(String[] args) throws IOException, InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(
				"https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
		driver.manage().window().maximize();

		String filePath = System.getProperty("user.dir") + "\\testdata\\caldata.xlsx";

		int rows = ExcelUtility.getRowCount(filePath, "sheet1");

		for (int r = 1; r <= rows; r++) {

			// Read data from excel
			String principal = ExcelUtility.getCellData(filePath, "sheet1", r, 0);
			String roi = ExcelUtility.getCellData(filePath, "sheet1", r, 1);
			String period1 = ExcelUtility.getCellData(filePath, "sheet1", r, 2);
			String period2 = ExcelUtility.getCellData(filePath, "sheet1", r, 3);
			String frequency = ExcelUtility.getCellData(filePath, "sheet1", r, 4);
			String expectedMaturityValue = ExcelUtility.getCellData(filePath, "sheet1", r, 5);

			// pass data into application
			driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(principal);
			driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(roi);
			driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(period1);

			Select per = new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
			per.selectByVisibleText(period2);

			Select freq = new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			freq.selectByVisibleText(frequency);

			driver.findElement(By.xpath("//div[@class='cal_div']//a[1]")).click();

			// validation

			String actualMaturityValue = driver.findElement(By.xpath("//span[@id='resp_matval']//strong")).getText();

			if (Double.parseDouble(expectedMaturityValue) == Double.parseDouble(actualMaturityValue)) {

				System.out.println("Test is Passed");
				ExcelUtility.setCellData(filePath, "sheet1", r, 7, "PASSED");
				ExcelUtility.fillGreenColor(filePath, "sheet1", r, 7);
			} else {
				System.out.println("Test is Failed");
				ExcelUtility.setCellData(filePath, "sheet1", r, 7, "FAILED");
				ExcelUtility.fillRedColor(filePath, "sheet1", r, 7);
			}
			Thread.sleep(3000);
			driver.findElement(By.xpath("//img[@class='PL5']")).click();

		}
		driver.quit();

	}

}
