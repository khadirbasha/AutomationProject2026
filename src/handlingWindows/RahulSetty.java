package handlingWindows;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RahulSetty {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().window().maximize();
		
		List<WebElement> alltags=driver.findElements(By.tagName("a"));
		
		
		System.out.println(alltags.size());
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		
		WebElement switchtab=driver.findElement(By.xpath("//a[text()='Open Tab']"));
		
		switchtab.click();
		System.out.println(switchtab.getText());
		
		String window=driver.getWindowHandle();
		System.out.println(window);
		driver.close();
		
		Set<String> windows=driver.getWindowHandles();
		
		System.out.println(windows);
		
		Iterator<String> it=windows.iterator();
		String child=it.next();
		String parent=it.next();
		
		driver.switchTo().window(child);
		
		
		
		
		
		

	}

}
