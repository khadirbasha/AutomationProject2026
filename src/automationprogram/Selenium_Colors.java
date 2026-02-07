package automationprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.Color;

public class Selenium_Colors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://login.yahoo.com/");
		
		WebElement next=driver.findElement(By.id("login-signin"));
		
		String color=next.getCssValue("background-color");
		System.out.println(color);
		
		String newValues=Color.fromString(color).asHex();
		System.out.println(newValues);
		
		
		
		
		
	}

}
