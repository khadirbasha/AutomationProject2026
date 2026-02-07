package handlingSyncronization;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitlyWait {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver =new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.name("q")).sendKeys("selenium");
		
		driver.findElement(By.name("q")).sendKeys(Keys.RETURN);
		
		driver.findElement(By.xpath("(//a[@jsname='UWckNb']//h3[text()='Selenium'])[1]")).click();
		
		JavascriptExecutor jar =(JavascriptExecutor)driver;
		
		jar.executeScript("window.scrollTo(0,500)");
		Thread.sleep(500);
		driver.findElement(By.xpath("//a[@class='selenium-button selenium-webdriver text-uppercase fw-bold']")).click();
		
		driver.navigate().back();
		
		List<WebElement> links=driver.findElements(By.tagName("//a"));
		
		int countlink=links.size();
		
		for(int i=0;i<countlink;i++) {
			
			WebElement link=links.get(i);
			
			String text=link.getText();
			
			System.out.println(text);
		}
//		driver.close();

	}

}
