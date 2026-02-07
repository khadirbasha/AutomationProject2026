package qspiderTesting;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Isselected {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().window().maximize();
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		// To enter button we have 3 ways to click using sendKeys(Keys.enter)
		//approach 1
		//driver.findElement(By.xpath("//input[@value='radio1']")).sendKeys(Keys.ENTER);
		//approach 2
		
		WebElement check=driver.findElement(By.xpath("//input[@value='radio1']"));
		check.click();
		boolean b1=check.isSelected();
		
		if(b1==true) {
			System.out.println("check is selected");
		}
		else {
			System.out.println("check is not selected");
		}
	}

}
