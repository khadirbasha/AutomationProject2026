package handlingWindows;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Guru99getWindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.guru99.com/articles_popup.php");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//*[text()='Click Here']")).click();
//		WebDriverWait wt= new WebDriverWait(driver,Duration.ofSeconds(5));
//		
//		wt.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//input[@name='emailid']")));
		driver.findElement(By.xpath("//input[@name='emailid']")).sendKeys("basha@gmail.com");
		driver.findElement(By.name("btnLogin")).click();
		

		
		String parentW=driver.getWindowHandle();
		System.out.println(parentW+"it will return single window");
		
		Set<String> windows=driver.getWindowHandles();
		System.out.println(windows+"it will return multiple windows");
		
		Iterator<String> it =windows.iterator();
		
		
		  String parentw= it.next();
		  String childw=it.next();
		  
		  driver.switchTo().window(childw);
		  
		  
		  
		  
		

	}

}
