package dropDown;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class OpenCard {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/admin/index.php?route=common/login");
		
		driver.manage().window().maximize();
		
//	// how do we get currentURl
//		System.out.println(driver.getCurrentUrl());
//		
//		WebElement username=driver.findElement(By.id("input-username"));
//		WebElement pwd=driver.findElement(By.id("input-password"));
//		
//		username.clear();
//		username.sendKeys("demo");
//		
//		pwd.clear();
//		pwd.sendKeys("demo");
		driver.findElement(By.xpath("//button[contains(text(),' Login')]")).click();
//		driver.close();
		
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		
		WebElement Sales=driver.findElement(By.xpath("//a[text()=' Sales']"));
		System.out.println(Sales.getText());
		
		Sales.click();
		
		Thread.sleep(500);
		WebElement orders=driver.findElement(By.xpath("//ul[@id='collapse-4']//li//a[text()='Orders']"));

		System.out.println(orders.getText());
		orders.click();
		
		JavascriptExecutor jar =(JavascriptExecutor)driver;
		jar.executeScript("window.scrollBy(0,200)");
		
		WebElement orderstatus=driver.findElement(By.xpath("//select[@id='input-order-status']"));
		
		System.out.println(orderstatus.getText());
		
		Select dropdown=new Select(orderstatus);
		
		List<WebElement> alloption=dropdown.getOptions();
		
		for(WebElement option:alloption)
		
		{
			if(option.getText().equals("Failed")) {
				
				option.click();
				break;
			}
			
		}
		
	}
	

}
