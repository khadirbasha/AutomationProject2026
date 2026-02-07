package automationprogram;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumAutosuggection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		
		driver.get("https://www.google.com/");
		
		driver.manage().window().maximize();
		
		
		driver.findElement(By.name("q")).sendKeys("devoop");
		
		
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		
		List<WebElement> li=driver.findElements(By.xpath("//li[@class='sbct']//div[@role='presentation']//span"));
		
		System.out.println(li.size());
		
		for(WebElement drop:li) {
			
			System.out.println(drop.getText());
			
			if(drop.getText().equals("devops tools"))
			{
				drop.click();
				break;
				
			}
			
		
		
	}

	}

}
