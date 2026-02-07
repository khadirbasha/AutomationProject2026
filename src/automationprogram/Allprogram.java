package automationprogram;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Allprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");



		driver.manage().window().maximize();
		
		WebElement radio=driver.findElement(By.xpath("//input[@value='radio2']"));
		
		boolean b1=radio.isDisplayed();
		System.err.println(b1);
		radio.click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(By.id("autocomplete")).sendKeys("ha");	
		
		List<WebElement> search=driver.findElements(By.xpath("//li[@class='ui-menu-item']//div"));
		

		System.out.println(search.size());
		
		for(WebElement link:search) 
		{
			
			if(link.getText().contains("Ghana")) 
			{
				link.click();
				break;
				
			}
		}
		
		WebElement dropdown=driver.findElement(By.id("dropdown-class-example"));
		boolean b2=dropdown.isSelected();
		System.out.println(b2);
		Select st= new Select(dropdown);
		
		List<WebElement> option=st.getOptions();
//		System.out.println(option.size());
//		System.out.println(option);
		
		for(WebElement getoption:option)
		{
			if(getoption.getText().equals("Option3")) 
			{
				getoption.click();
				System.out.println(getoption.getText());
				break;
			}
			
			
		}


		WebElement link=driver.findElement(By.xpath("//a[text()='Open Tab']"));
		link.click();

        String singlewindow= driver.getWindowHandle();
        System.out.println(singlewindow);
        
        Set<String> allwindow=driver.getWindowHandles();
        System.out.println("Parent windows:"+allwindow);
          Iterator<String> it=allwindow.iterator();
         String parent= it.next();
         String child=it.next();
         
         driver.switchTo().window(parent);
        System.out.println(link.getText());
        
        driver.findElement(By.id("alertbtn")).click();
        driver.switchTo().alert().accept();
        
        driver.quit();
         
         
	}

}
