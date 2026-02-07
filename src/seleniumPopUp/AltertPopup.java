package seleniumPopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AltertPopup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		
		  WebDriver driver = new ChromeDriver();
		  
		  driver.manage().window().maximize();
		  
		  driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		  
		  driver.findElement(By.id("confirmbtn")).click();
		  
//		  driver.switchTo().alert().accept();
		  
		  driver.switchTo().alert().dismiss();
		  
		  driver.close();
		  
		  

	}

}
