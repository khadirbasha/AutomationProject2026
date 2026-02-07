package actionandmouse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
        
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("https://demo.opencart.com/"));
		
		WebElement desktop=driver.findElement(By.xpath("//a[text()='Desktops']"));
		
		WebElement macmanue=driver.findElement(By.xpath("//a[text()='Mac (1)']"));
		
		Actions act= new Actions(driver);
		
		act.moveToElement(desktop).moveToElement(macmanue).click().perform();
		
		

	}

}
