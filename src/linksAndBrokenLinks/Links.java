package linksAndBrokenLinks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Links {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		
       driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
//		driver.findElement(By.linkText("Amazon miniTV")).click();
		
//		driver.findElement(By.partialLinkText("miniTV")).click();

	}

}
