package basicTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");

		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\Roopak_Surisetty\\Documents\\TestDocuments\\Test1.txt");
		
		if (driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("Test1.txt")) {
			System.out.println("File is Successfully uploaded");
		}
		else
		{
	
			System.out.println("upload failed");
		}	
		String location1="C:\\Users\\Roopak_Surisetty\\Documents\\TestDocuments\\Test1.txt";
		String location2="C:\\Users\\Roopak_Surisetty\\Documents\\TestDocuments\\Test2.txt";
		
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(location1+"\n"+location2);
		
		int files=driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
		if (files==3) {
			System.out.println("File is Successfully uploaded");
		}
		else
		{
			System.out.println("upload failed");
		}
		
	}

}
