package automationprogram;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Suggestion {
	
	public static void main(String [] args) throws InterruptedException {
		
		
System.setProperty("webdriver.chrome.driver", "");
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.findElement(By.id("autocomplete")).sendKeys("in");
		Thread.sleep(500);
		List<WebElement>list=driver.findElements(By.xpath("//li[@class='ui-menu-item']//div"));
		
		System.out.println();
		System.out.println(list.size());
		
		for(WebElement titlelist:list) 
		{
			
			titlelist.getText().contains("Finland");
			titlelist.click();
			System.out.println(titlelist.getText());
			break;
			
		}
		


		
		
	}
}
