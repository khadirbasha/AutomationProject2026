package handlingExceptionSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StalementException {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		WebElement link=driver.findElement(By.xpath("//a[text()='Open Tab']"));
		System.out.println(link.getText());
		link.click();
		
		driver.navigate().back();
		
		Thread.sleep(500);
		
		try 
		{
		   
			link.click();
		
		}
		catch(StaleElementReferenceException e)
		{
			
			
			link=driver.findElement(By.xpath("//a[text()='Open Tab']"));
			link.click();
		}
		
		
		
		
	}

}
