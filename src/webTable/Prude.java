package webTable;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prude {

	public static void main(String[] args) {
		// TODO Auto-generated method stuby
		
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
	
	WebDriver driver = new ChromeDriver();
	
	driver.get("https://www.prudential.com/");
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	
	driver.findElement(By.linkText("Find an advisor")).click();
	
	
	}

}
