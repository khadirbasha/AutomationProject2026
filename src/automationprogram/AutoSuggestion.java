package automationprogram;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		System.setProperty("webdriver.chrome.driver", "");
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		
		driver.findElement(By.name("q")).sendKeys("Selenium ");
		
		List<WebElement> suggestion=driver.findElements(By.xpath("//li[@role='presentation']//span"));
		
		System.out.println("Size of Auto suggestion :" + suggestion.size());
		
		for(WebElement list:suggestion)
		{
			
			if(list.getText().contains(" latest version")) {
				
				list.click();
				break;
//				System.out.println(list.getText());
			}
		}

	}

}
