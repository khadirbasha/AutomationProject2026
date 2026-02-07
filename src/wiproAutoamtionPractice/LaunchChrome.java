package wiproAutoamtionPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LaunchChrome {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().window().maximize();
		
		WebElement radio=driver.findElement(By.xpath("//input[@value='radio1']"));
		
		radio.click();
		
		System.out.println(radio.isSelected());
		
		Thread.sleep(500);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.id("autocomplete")).sendKeys("in");
		
		List<WebElement> autos=driver.findElements(By.xpath("//li[@class=\"ui-menu-item\"]//div"));
		System.out.println(autos.size());
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		for(WebElement auto:autos) {
			
			System.out.println(auto.getText());
			
			if(auto.getText().equals("China")) {
				
				auto.click();
			}
		}
		
		Thread.sleep(500);
		WebElement set= driver.findElement(By.id("dropdown-class-example"));
		
		Select st= new Select(set);
		
		    List<WebElement> drop=st.getOptions();
		for(WebElement option:drop)
		{
			
			System.out.println(option.getText());
			
			if(option.getText().equals("Option3")) {
				
				option.click();
				break;
			}
		}
		
		
		
		driver.close();
		
		

	}

}
