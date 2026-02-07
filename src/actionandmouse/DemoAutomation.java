package actionandmouse;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DemoAutomation {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Pinjari");
		driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Basha");;
		
		driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("Basha218");
		Thread.sleep(500);
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("basha218@gmail.com");
	
		driver.findElement(By.xpath("//*[@ng-model='Phone']")).sendKeys("332342311");
		
		WebElement gender=driver.findElement(By.xpath("//*[@value='Male']"));
		
		gender.click();
		
		boolean b1=gender.isSelected();
		System.out.println(b1);
		
		List<WebElement> hobbies=driver.findElements(By.xpath("//input[@type='checkbox']"));
          System.out.println(hobbies.size());
          
//          for(int i=0;i<hobbies.size();i++) {
//        	  
//        	  hobbies.get(i).click();
////          }
//		  for(WebElement check:hobbies) {
//			  
//			  check.click();
//			  boolean b2=check.isSelected();
//			  System.out.println(b2);
//			  System.err.println(check.getText());
//		  }
//		  Thread.sleep(500);
//		  WebElement lagu=driver.findElement(By.xpath("//div[@style='display: block;']"));
//		  lagu.click();
		  
		  JavascriptExecutor jar =(JavascriptExecutor)driver;
		  jar.executeScript("window.scrollTo(0,500)");
		  
//		  System.out.println(lagu.getText());
//		  
//		  Select check=new Select(lagu);
//		  check.selectByVisibleText("Hindi");
		  
//		  List<WebElement> checkbox=check.getOptions();
		  
//		  for(WebElement lagunage:checkbox) 
//		  {
//			  
//			  if(lagunage.getText().equals("Italian")) {
//				  lagunage.click();
//				  break;
//			  }
//			  
//		  }
		
		  
		  
//		WebElement dropdonw=  driver.findElement(By.xpath("//select[@id='Skills']"));
//		System.out.println(dropdonw.getText());
//		Select skilldrop = new Select(dropdonw);
//		List<WebElement> alloption=skilldrop.getOptions();
		
		
//		for(WebElement option:alloption) {
//			
//			if(option.getText().contains("Java")) {
//				
//				option.click();
//				break;
//				
//			}
//		}
//		
		 WebElement country= driver.findElement(By.xpath("//span[@role='combobox']"));
		 Select st=new Select(country);
		 st.selectByVisibleText("India");
//		driver.close();
		
	}

}
