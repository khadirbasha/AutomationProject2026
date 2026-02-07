package webTable;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		
		JavascriptExecutor jar=(JavascriptExecutor)driver;
		jar.executeScript("window.scrollBy(0,500)");
		
		int  th=driver.findElements(By.xpath("//thead//tr/th")).size();
		System.out.println(th);
		
		int tr=driver.findElements(By.xpath("//legend[text()='Web Table Fixed header']//parent::fieldset//tbody//tr")).size();
		
		System.out.println(tr);
		
		for(int i=2;i<th;i++) {
			
			for(int j=1;j<tr;j++) {
				
				driver.findElement(By.xpath("//tbody//tr//td[text()='Alex']")).getText();
			}
			
			System.out.println();
		}
		
//		driver.close();

	}

}
