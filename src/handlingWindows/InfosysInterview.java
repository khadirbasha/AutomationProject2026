package handlingWindows;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class InfosysInterview {

	public static void main(String[] args) {
		
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demo.automationtesting.in/Register.html");
		System.out.println(driver.getTitle());
		
		WebElement swit=driver.findElement(By.xpath("//a[text()='SwitchTo']"));
		
		System.out.println(swit.getText());
		
		Actions act= new Actions(driver);
		
		act.moveToElement(swit).perform();
		
		WebElement window=driver.findElement(By.xpath("//a[text()='Windows']"));
		
		System.out.println(window.getText());
		window.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//button[contains(text(),'    click   ')]")).click();
		
		System.out.println("this is child getTitle:"+driver.getTitle());
		System.out.println("this is getCurrentUrl:"+driver.getCurrentUrl());
		
		Set<String> windows=driver.getWindowHandles();
		System.out.println("this is windows:"+windows);
		
		Iterator<String> it=windows.iterator();
		
		String parent=it.next();
		 
		String child=it.next();
		
		driver.switchTo().window(parent);
		
		System.out.println("back to paren window:"+driver.getTitle());
		
	}
}
