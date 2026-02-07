package dropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class RahulShettyDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver  = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().window().maximize();
		
		 System.out.println(driver.getCurrentUrl());
		 
		 System.out.println(driver.getTitle());
		 
		WebElement select= driver.findElement(By.xpath("//select[@id='dropdown-class-example']"));
		
		System.out.println(select.getText());
		
		Select s1= new Select(select);
		
		List<WebElement> dropoption=s1.getOptions();
		
		for(WebElement option:dropoption) {
			
			option.getText().equals("Option3");
			
			option.click();
		}
		
		
		

	}

}
