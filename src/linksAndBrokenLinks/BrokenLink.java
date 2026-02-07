package linksAndBrokenLinks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BrokenLink {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://practice.expandtesting.com/drag-and-drop");
		
       driver.manage().window().maximize();
       
       WebElement draga=driver.findElement(By.id("column-a"));
       
       WebElement dragb=driver.findElement(By.id("column-b"));
       
       Actions act = new Actions(driver);
       
       act.dragAndDrop(draga, dragb).build().perform();

	}

}
