package iframes;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");

		driver.manage().window().maximize();
		JavascriptExecutor jar=(JavascriptExecutor)driver;
		jar.executeScript("window.scrollBy(0,700)");
		
		driver.findElement(By.id("name")).sendKeys("Selenium_frames");
		driver.switchTo().frame("frm1");
		
		WebElement dropdown=driver.findElement(By.xpath("//label[@class='inp']//b//parent::label//following-sibling::select[@id='course']"));
	
		Select set= new Select(dropdown);
		
		set.selectByVisibleText("Java");
		
		driver.switchTo().defaultContent();
		
				

	}

}
