package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage2 {
	
		
	WebDriver driver;
	
	//Constructor - to initiate Driver
	LoginPage2(WebDriver driver){	
		this.driver=driver;		
	}
	
	//Locators
	By userName=By.xpath("//input[@placeholder='Username']");
	By password=By.xpath("//input[@placeholder='Password']");
	By loginButton=By.xpath("//button[normalize-space()='Login']");
	
	//Action Methods
	
	public void setUserName(String name) {
		driver.findElement(userName).sendKeys(name);
	}
	
	public void setPassword(String pwd) {
		driver.findElement(password).sendKeys(pwd);
	}
	
	public void clickLogin() {
		driver.findElement(loginButton).click();
	}

}
