package actionandmouse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropbasic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.navigate().to("https://practice.expandtesting.com/drag-and-drop");
		
		WebElement  ad=driver.findElement(By.id("column-a"));
		WebElement  ab=driver.findElement(By.id("column-b"));
		Actions act= new Actions(driver);
		act.dragAndDrop(ad, ad).perform();
		

	}

}
