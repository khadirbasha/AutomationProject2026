package automationprogram;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DemoSelect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		

		driver.get("https://demo.automationtesting.in/Register.html");
		
		driver.manage().window().maximize();

		JavascriptExecutor jar=(JavascriptExecutor)driver;
		
		jar.executeScript("window.scrollBy(0,500)");
		
		
		WebElement skill=driver.findElement(By.id("Skills"));
		
		Select drop= new Select(skill);
		List<WebElement> select=drop.getOptions();
		
		int count=select.size();
		
		ArrayList<String> al= new ArrayList<String>();
		
	  for(int i=0;i<count;i++) 
	  {
		 WebElement option= select.get(i);
		if(option.getText().contains("iPhone")) 
		{
			option.click();
			String text=option.getText();
			
			System.out.println(text);
			break;
			
		}
		
		
		
		
		  
	  }
	  
	  WebElement country=driver.findElement(By.xpath("//span[@class='select2-selection select2-selection--single']"));
	  
	  
	  Select st= new Select(country);
	  
	  
	 List<WebElement> coption= st.getOptions();
	 
	int ccount= coption.size();
	
	
	for(int i=0;i<ccount;i++) {
		
		
		WebElement alloption=coption.get(i);
		
		if(alloption.getText().contains("India"))
		{
			
			String text=alloption.getText();
			alloption.click();
			
			System.out.println(text);
		}
	}
	  


	}

}
