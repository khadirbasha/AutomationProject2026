package javaScripExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flashcolors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.twoplugs.com/");
		
		driver.manage().window().maximize();
		
		WebElement blikcolor=driver.findElement(By.xpath("//html/body/div/header/div/ul/li[2]/a"));
		
		
		

	}

}
