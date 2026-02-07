package dropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().window().maximize();
		
		System.out.println(driver.getCurrentUrl());
		
		WebElement dropdown=driver.findElement(By.xpath("//select[@name='dropdown-class-example']"));
		
		Select drpcountry= new Select(dropdown);
		
//		drpcountry.selectByVisibleText("Option3");
//		drpcountry.selectByValue("option2");
//		drpcountry.selectByIndex(2);
		
		
		
		//selecting the option without using select methodas
		
		List<WebElement> alloption=drpcountry.getOptions();
		
		for(WebElement option:alloption) 
		{
			if(option.getText().equals("Option3"))
			{
				
				option.click();
				break;
			}
			
		}
		
		
		
		

		
	}

}
