package HandlingDropDowns;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		//get method will load the completely page loaded 
		
		driver.get("https://google.com");
		
		driver.manage().window().maximize();
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		WebElement search=driver.findElement(By.xpath("//textarea[@aria-label='Search']"));
		search.sendKeys("selenium automation testing");
		search.sendKeys(Keys.ENTER);
		
		String xp="//span[@class='VuuXrf']";
		
		List<WebElement> link=driver.findElements(By.xpath("xp"));
		
		int count=link.size();
		
		for(int i=0;i<count;i++) {
			
			WebElement wb =link.get(i);
			String t=wb.getText();
			System.out.println(t);
			
		}
		
		link.get(count-1).click();

	}

}
