package HandlingDropDowns;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MphasisEPF {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		

	    driver.navigate().to("https://mphasisin.service-now.com/ExEmployeeServiceForm");
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
	    
	    driver.findElement(By.id("requestedBy")).sendKeys("Basha");
	    driver.findElement(By.id("requestedFor")).sendKeys("pinjari khadir basha");
	    
	   WebElement courty= driver.findElement(By.xpath("//select[@name='CountryCode']"));
	   System.out.println(courty.getText());
	   Select drop = new Select(courty);
	   drop.selectByVisibleText("China");
	   
	   
	   List<WebElement> option=drop.getOptions();
	   
	   
	   for(WebElement get:option) {
	   
		   if(get.getText().equals("India"))
		   {
			   get.click();
			   break;
		   }
   }
	   
	   driver.findElement(By.id("contact")).sendKeys("7353046775");
	   driver.findElement(By.id("RequestedforEmployeeID")).sendKeys("2347908");
	   driver.findElement(By.id("EmailID")).sendKeys("pkhadarbasha218@gmail.com");
	   
	   WebElement querytype=driver.findElement(By.id("queryType"));
	   
	   Select st = new Select(querytype);
	   
	   List<WebElement> dp=st.getOptions();
	   
	   for(WebElement alloption:dp) {
		   
		   if(alloption.getText().equals("Tax Documents")) {
			   alloption.click();
			   break;
		   }
		   
		   
	   }
	   
	   driver.findElement(By.id("querySummary")).sendKeys("I need full and final settlements");
	   driver.findElement(By.id("queryDescription")).sendKeys("final settlement");
	   driver.findElement(By.id("CaptchaEnter")).sendKeys("gDuL7w");
	   driver.close();
	    
	}

}
