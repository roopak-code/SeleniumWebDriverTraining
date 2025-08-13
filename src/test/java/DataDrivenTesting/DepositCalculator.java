package DataDrivenTesting;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DepositCalculator {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.cit.com/cit-bank/resources/calculators/certificate-of-deposit-calculator");;
		driver.manage().window().maximize();

		String filePath=System.getProperty("user.dir")+"\\testdata\\depositCalculator.xlsx";
		
		int rows=ExcelUtility.getRowCount(filePath, "sheet1");
		
		for(int i=1; i<=rows; i++) {
			
			String depositAmount=ExcelUtility.getCellData(filePath, "sheet1", i,0);
			String length=ExcelUtility.getCellData(filePath, "sheet1", i,1);
			String interestRate=ExcelUtility.getCellData(filePath, "sheet1", i,2);
			String compounding=ExcelUtility.getCellData(filePath, "sheet1", i,3);
			String expectedAmount=ExcelUtility.getCellData(filePath, "sheet1", i,4);
			
			driver.findElement(By.xpath("//input[@id='mat-input-0']")).clear();
			driver.findElement(By.xpath("//input[@id='mat-input-0']")).sendKeys(depositAmount);
			driver.findElement(By.xpath("//input[@id='mat-input-1']")).clear();
			driver.findElement(By.xpath("//input[@id='mat-input-1']")).sendKeys(length);
			driver.findElement(By.xpath("//input[@id='mat-input-2']")).clear();
			driver.findElement(By.xpath("//input[@id='mat-input-2']")).sendKeys(interestRate);
			
//			driver.findElement(By.xpath("//div[@class='mat-select-arrow-wrapper ng-tns-c109-4']")).click();
//			driver.findElement(By.xpath("//span[normalize-space()='Compounded Monthly']")).click();
			
//			Select comp=new Select(driver.findElement(By.xpath("//mat-select[@id='mat-select-0']")));
//			comp.selectByVisibleText(compounding);
			
			//driver.findElement(By.xpath("//mat-select[@id='mat-select-0']")).click();
			//driver.findElement(By.xpath("//span[@class='mat-option-text'][normalize-space()='Compounded Monthly']")).click();
			
			Thread.sleep(3000);
			driver.findElement(By.xpath("//button[@id='CIT-chart-submit']//div[@class='mdc-button__ripple']")).click();
			String actualAmount=driver.findElement(By.xpath("//span[@id='displayTotalValue']")).getText();
			
			if (actualAmount.equals(expectedAmount)) {	
				System.out.println("Test is passed");
				ExcelUtility.setCellData(filePath,  "sheet1", i,6, "PASSED");
				ExcelUtility.fillGreenColor(filePath, "sheet1", i,6);
			}else {
				System.out.println("Test is failed"+actualAmount);
				ExcelUtility.setCellData(filePath,  "sheet1", i,6, "FAILED");
				ExcelUtility.fillRedColor(filePath, "sheet1", i,6);
			}
			Thread.sleep(3000);
			
		}
		driver.quit();
	}

}
