package dropDown;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Omayo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/2013/05/page-one.html");
		
		driver.manage().timeouts().pageLoadTimeout(30,TimeUnit.SECONDS);
		
		WebElement olderselect=driver.findElement(By.xpath("//select[@id='drop1']"));
		
		System.out.println(olderselect.getText());
		
		Select drop= new Select(olderselect);
		
		List<WebElement> alloption=drop.getOptions();
		
		for(WebElement option:alloption) {
			
			option.getText().equals("doc 4");
			
			option.click();
			break;
			
		}

	}

}
