package dropDown;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class RahulShetty {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().window().maximize();
		WebElement radio=driver.findElement(By.xpath("//input[@value='radio1']"));
		
		radio.click();
		
		boolean display=radio.isSelected();
		System.out.println(display);
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		WebElement suggession=driver.findElement(By.id("autocomplete"));
		suggession.sendKeys("in");
		
		Thread.sleep(500);
		List<WebElement>  countries=driver.findElements(By.xpath("//ul[@id='ui-id-1']//li[@class='ui-menu-item']//div"));
		
		System.out.println(countries.size());
		
		for(WebElement list:countries) {
			
			if(list.getText().contains("China")) 
			
			{
				list.click();
				break;
			}
			
			
		}
		
		WebElement drop=driver.findElement(By.id("dropdown-class-example"));
		
		Select s1= new Select(drop);
		List<WebElement> option=s1.getOptions();
		
		for(WebElement list1:option)
		{
			if(list1.getText().equals("Option2")) {
				
				list1.click();
				break;
			}
		}
		
		List<WebElement> checkbox=driver.findElements(By.xpath("//input[@type='checkbox']"));
		
		
		int totalcheck=checkbox.size();
		
		for(int i=totalcheck-1;i<totalcheck;i++) 
		
		{
			
			checkbox.get(i).click();
		}
		
		
//		System.out.println(checkbox.size());
//			
//		for(int i=0;i<checkbox.size();i++) {
//			
//			checkbox.get(i).click();
//		}
		
		
		


		
		
		driver.close();
//		

	}

}
