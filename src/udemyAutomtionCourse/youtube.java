package udemyAutomtionCourse;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class youtube {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.youtube.com/");
		driver.manage().window().maximize();
		WebElement dr=driver.findElement(By.xpath("//input[@name=\"search_query\"]"));
		dr.sendKeys("chikiri chikiri");
		Thread.sleep(2000);
		dr.sendKeys(Keys.ENTER);
		
		Thread.sleep(3000);
		
		driver.close();
		;

	}

}
