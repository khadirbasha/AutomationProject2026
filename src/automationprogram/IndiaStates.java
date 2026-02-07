package automationprogram;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class IndiaStates {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
//		System.setProperty("", "");
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.mapsofindia.com/states/");
	
		
		driver.manage().window().maximize();
		
		WebElement india =driver.findElement(By.name("dir"));
		
		System.out.println(india.getText());
		
		Select s1= new Select(india);
		
//		s1.selectByVisibleText("Bengaluru");
		List<WebElement> list=s1.getOptions();
		Thread.sleep(500);
		for(WebElement states:list) 
		{
			
			if(states.getText().equals("Goa"));
			states.click();
			break;
		}

	}

}
