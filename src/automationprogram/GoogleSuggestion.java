package automationprogram;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSuggestion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.bing.com/?cc=in");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(By.name("q")).sendKeys("Selenium");
		
		List<WebElement> list=driver.findElements(By.xpath("//li[@class='sa_sg ']//span"));
		
		System.out.println(list.size());
		

          for(WebElement listtitle:list) 
          
          {
        	  
        	  if(listtitle.getText().equals("download"))
        	  {
        		  listtitle.click();
        		  System.out.println(listtitle.getText());
        		  break;
        		  
        	  }
        	  
          }


		



	}

}
