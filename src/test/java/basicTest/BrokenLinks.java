package basicTest;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

		driver.get("http://www.deadlinkcity.com/");

		driver.manage().window().maximize();
		
		List<WebElement> links=driver.findElements(By.tagName("a"));
		
		System.out.println("Total number of links: "+links.size());
		
		int noOfBrokenLinks=0;
		
		for (WebElement x:links) {
			String hrefValue=x.getAttribute("href");
			
			if (hrefValue==null || hrefValue.isEmpty()) {
				System.out.println("href value is null or empty. So not possible to check");
				continue;
			}
			
			try{
				
			URL linksUrl=new URL(hrefValue); // converting string to url
			HttpURLConnection connection=(HttpURLConnection) linksUrl.openConnection(); // open connection to the server
			connection.connect(); //connect to server and send request to server
	
			if(connection.getResponseCode()>400) {
				System.out.println(hrefValue+"--->Broken Link");
				noOfBrokenLinks++;
			}
			else {
				System.out.println(hrefValue+"---->Not a broken link");
			}
			}
			catch (Exception e) {
				System.out.println(e.getMessage());
			}
							
		}
		
		System.out.println("Number of broken links: "+noOfBrokenLinks);
		
		driver.quit();

	}

}
