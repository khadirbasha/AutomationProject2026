package xpathAxes;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleAuto {

	public static void main(String[] args) {


		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		
		driver.findElement(By.name("q")).sendKeys("t");
		
		List<WebElement> li=driver.findElements(By.xpath("//li[@class='sbct PZPZlf sbre']//span"));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("this lis size:"+li.size());
		
		
		for(WebElement list:li) {
			
			
			if(list.getText().contains("oday gold rate"))
			{
				list.click();
				System.out.println(list.getText());
				break;
			}
		}

	}

}
