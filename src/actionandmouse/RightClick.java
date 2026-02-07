package actionandmouse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo/accesskeys.html");
		
		driver.manage().window().maximize();
		
		WebElement rightclick=driver.findElement(By.xpath("//span[text()='right click me']"));
		
		System.out.println(rightclick.getText());
		
		Actions act = new Actions(driver);
		
		act.contextClick(rightclick).build().perform();
		

	}

}
