package actionandmouse;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\chromedriver.exe");

		
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.navigate().to("https://www.flightcentre.co.za/");
		
		WebElement help=driver.findElement(By.xpath("//a[text()='Help']"));
		
		System.out.println(help.getText());
		
		
		Actions act = new Actions(driver);
		
		act.moveToElement(help).build().perform();

	}

}
