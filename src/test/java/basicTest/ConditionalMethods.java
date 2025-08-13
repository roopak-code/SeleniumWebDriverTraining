package basicTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/register?returnUrl=%2F");
		
		driver.manage().window().maximize();
		
		// isDisplayed()
		WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		System.out.println("Display Status of the logo: "+logo.isDisplayed());
		
		// isEnabled()
		
		Boolean enabledStatus=driver.findElement(By.xpath("//input[@id='FirstName']")).isEnabled();
		System.out.println(enabledStatus);
		
		// isSelected
		
		Boolean checkBocSelected=driver.findElement(By.xpath("//input[@value='true']")).isSelected();
		
		System.out.println(checkBocSelected);
		
		WebElement male_rb=driver.findElement(By.cssSelector("input#gender-male"));
		WebElement female_rb=driver.findElement(By.cssSelector("input#gender-female"));
		
		System.out.println("Before Selection.........");
		System.out.println(male_rb.isSelected());
		System.out.println(female_rb.isSelected());
		
		male_rb.click();
		
		System.out.println("After Male Selection.........");
		System.out.println(male_rb.isSelected());
		System.out.println(female_rb.isSelected());
		
		female_rb.click();
		
		System.out.println("After Female Selection.........");
		System.out.println(male_rb.isSelected());
		System.out.println(female_rb.isSelected());

	}

}
