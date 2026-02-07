package webTable;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Bookingtick {

	public static void main(String[] args) {
		// TODO Auto-generated method stubm
		
//		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.goibibo.com/flights/");
		
		driver.manage().window().maximize();
		
		WebElement flight=driver.findElement(By.xpath("//span[text()='Flights']"));
		
		
		System.out.println(flight.getText());
		
		flight.click();
		
//		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(By.xpath("//span[text()='Bengaluru, India']")).click();
		driver.findElement(By.xpath("(//span[text()='To']//following-sibling::p[text()='Enter city or airport']")).sendKeys("bangalore");
		
		driver.findElement(By.xpath("//p[text()='2 Adults']")).click();
		
//		driver.close();
		
		
		

	}

}
