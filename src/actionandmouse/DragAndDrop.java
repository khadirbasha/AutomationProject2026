package actionandmouse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.get("http://dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");

		driver.manage().window().maximize();
		
		WebElement Seoul=driver.findElement(By.xpath("//div[@id='box5']"));
		
		WebElement southkorea=driver.findElement(By.xpath("//div[text()='South Korea']"));
		
		Actions act= new Actions(driver);
		
		act.dragAndDrop(Seoul, southkorea).perform();
		
		
		
		
		

	}

}
