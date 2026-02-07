package handlingWindows;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		WebElement open=driver.findElement(By.xpath("//button[text()='Open Window']"));
		
		open.click();
		System.out.println(open.getText());
		
		driver.manage().window().maximize();
		String window=driver.getWindowHandle();
		System.out.println(window);
		
		  Set<String> windows=driver.getWindowHandles();
		  Iterator<String> it=windows.iterator();
		  
		  String parent=it.next();
		  String chaild=it.next();
		  
		  driver.switchTo().window(chaild);
		  
		  WebElement checkbox=driver.findElement(By.xpath("//input[@id='checkBoxOption1']"));
		  
		  boolean bl=checkbox.isDisplayed();
		  checkbox.click();
		  System.out.println(bl);
		  
		  driver.quit();

	}

}
