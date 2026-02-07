package actionandmouse;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsDemo {
	
	
	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		System.out.println("this getTile method"+driver.getTitle());
		System.out.println("this getCurrentUrl method:"+driver.getCurrentUrl());
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.automationtesting.in/Register.html");
		
		WebElement switchh=driver.findElement(By.xpath("//a[text()='SwitchTo']"));
		
		System.out.println(switchh.getText());
		
		Actions act= new Actions(driver);
		act.moveToElement(switchh).perform();
		
		WebElement alert=driver.findElement(By.xpath("//a[text()='Alerts']"));
		
		System.out.println(alert.getText());
		
		
		Actions at= new Actions(driver);
		
		at.contextClick().perform();
//		driver.quit();
		
		
		
		
	}

}
