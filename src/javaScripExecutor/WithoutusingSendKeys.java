package javaScripExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WithoutusingSendKeys {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/login/device-based/regular/login/?login_attempt=1&lwv=120&lwc=1348028");
		
		WebElement element=driver.findElement(By.id("email"));
		
		WebElement password=driver.findElement(By.id("pass"));
		
		WebElement login=driver.findElement(By.xpath("//button[text()='Log in']"));
		
		JavascriptExecutor jar=(JavascriptExecutor)driver;
		
		jar.executeScript("arguments[0].value='basha';",element);
		
		jar.executeScript("arguments[0].value='khadir';",password);
		
		jar.executeScript("arguments[0].click();",login);
		
		
		
		
		
		
	}

}
