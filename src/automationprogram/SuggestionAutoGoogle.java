package automationprogram;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SuggestionAutoGoogle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://google.com/");
		
		driver.manage().window().maximize();
		
		WebElement search=driver.findElement(By.name("q"));
		search.sendKeys("java selenium");
		
		System.out.println(search.getAttribute("name"));
		
		List<WebElement> auto=driver.findElements(By.xpath("//li[@class='sbct PZPZlf']"));
		
		int count=auto.size();
		
		System.out.println(count);
		
		for(WebElement links:auto ) 
		{
			
			if(links.getText().contains(" tutorial")) 
			{
				links.click();
				break;
			}
			
		}
		
		
		

	}

}
