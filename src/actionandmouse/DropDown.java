package actionandmouse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.navigate().to("https://practice.expandtesting.com/drag-and-drop");
		
		WebElement b=driver.findElement(By.id("column-a"));
		
		WebElement a=driver.findElement(By.id("column-a"));
		
		Actions act = new Actions(driver);
		
		act.dragAndDrop(b, a).perform();
		driver.quit();

	}

}
