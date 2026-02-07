package wiproAutoamtionPractice;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PracticeSelenium {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stubs
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//		List<WebElement> radios=driver.findElements(By.xpath("//input[@type='radio']"));
//		System.out.println(radios.size());
//		for(int i=0;i<=radios.size();i++) 
//		{
//			
//			
//			radios.get(i).click();
//			
//		}
		
		WebElement radio1=driver.findElement(By.xpath("//input[@value='radio1']"));
		Thread.sleep(5000);
		radio1.click();
		
		boolean radio=radio1.isSelected();
		System.out.println(radio);
		
		driver.findElement(By.id("autocomplete")).sendKeys("in");
		
		List<WebElement> autos=driver.findElements(By.xpath("//li[@class='ui-menu-item']//div"));
		System.out.println(autos.size());
		
		for(WebElement suggest:autos) 
		{
			
			System.out.println(suggest.getText());
			if(suggest.getText().equals("India")) {
				
				suggest.click();
			}
			
		}
		
		WebElement dropd=driver.findElement(By.id("dropdown-class-example"));
		
		Select st= new Select(dropd);
		
		//st.selectByIndex(2);
		//st.selectByValue("option2");
		//st.selectByVisibleText("Option3");
		
		List<WebElement> Doption=st.getOptions();
		
		for(WebElement option:Doption) 
		{
			
			System.out.println(option.getText());
			if(option.getText().equals("Option2"))
				
			{
				
				option.click();
				break;
				
			}
			
		}
		
//		List<WebElement> checkbox=driver.findElements(By.xpath("//legend[text()='Checkbox Example']//following::label//input[@type='checkbox']"));
//		
//		System.out.println(checkbox.size());
//		
//		for(int i=0;i<=checkbox.size();i++) {
//			
//			checkbox.get(i).click();
//			
//		}
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//button[text()='Open Window']")).click();
		
		String window=driver.getWindowHandle();
		System.out.println(window);
		Set<String> windows=driver.getWindowHandles();
		System.out.println(windows);
		
		Iterator<String> it=windows.iterator();
		
		String parent =it.next();
		String child =it.next();
		
		driver.switchTo().window(parent);
		//driver.quit();
		
		driver.findElement(By.xpath("//a[text()='Open Tab']")).click();
		String wd=driver.getWindowHandle();
		System.out.println(wd);
		WebElement textchild=driver.findElement(By.xpath("//p[text()='Need Help? email us']//following::span[text()='info@qaclickacademy.com']"));
		
		System.out.println(textchild.getText());
		Set<String> wds=driver.getWindowHandles();
		Iterator<String> wdts=wds.iterator();
		
		String pt=wdts.next();
		
		String chd=wdts.next();
		driver.switchTo().window(pt);
		
//     	driver.close();

	}

}
