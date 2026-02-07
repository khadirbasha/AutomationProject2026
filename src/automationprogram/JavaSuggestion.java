package automationprogram;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaSuggestion {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://www.google.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("java tutorial");
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		
//		List<WebElement> suggestion=driver.findElements(By.xpath("//li[@class='sbct PZPZlf']//div[@role='option']//div[1]//span"));
		List<WebElement> suggestion=driver.findElements(By.xpath("//li[@class='sbct PZPZlf']//div[@role='presentation']//span"));
		Thread.sleep(100);
		
		System.out.println("print alls :"+ suggestion.size());
		
		for(WebElement list:suggestion) {
			
			System.out.println(list.getText());
			
			if(list.getText().contains("java tutorial for beginners")) {
				
				list.click();
				break;
			}
		}
		
//		driver.close();

	}

}
