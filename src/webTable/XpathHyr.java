package webTable;

import java.time.Duration;
import java.util.List;

import javax.swing.plaf.synth.SynthOptionPaneUI;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import dev.failsafe.internal.util.Assert;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class XpathHyr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		
		driver.manage().window().maximize();
		
		JavascriptExecutor jar=(JavascriptExecutor)driver;
		jar.executeScript("window.scrollBy(0,800)");
		
     //driver.quit();
		
		  List<WebElement> tableheader=driver.findElements(By.xpath("//table[@id='contactList']//tr/th"));
		  
		 int countHeader= tableheader.size();
		 
		 
		 
		 for(WebElement headercoloum:tableheader) 
		 {
			 String value=headercoloum.getText();
			 System.out.println(value);
			 
		 }
		 
		 System.out.println("============");
		 
		 
		 List<WebElement> tabledata=driver.findElements(By.xpath("//table[@id='contactList']//td[2]"));
		 
	int tdata=tabledata.size();
	
	for(WebElement data:tabledata) {
		
		String value1=data.getText();
		if(value1.contains("Giovanni Rovelli")) 
		{
			
			
			System.out.println(value1);
			break;
		}
		
	}
	
	System.out.println("==============");
	
	WebElement radio=driver.findElement(By.xpath("//td[text()='Maria Anders']/preceding-sibling::td//input"));
	System.out.println(radio.getText());
	radio.click();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	WebElement link=driver.findElement(By.xpath("//td[text()='Roland Mendel']/following-sibling::td[3]/a"));
		
	System.out.println(link.getText());
	link.click();
	}

}
