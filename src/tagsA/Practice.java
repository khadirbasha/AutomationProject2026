package tagsA;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Practice {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		WebElement radio=driver.findElement(By.xpath("//input[@value='radio1']"));
		
		radio.click();
		boolean b1=radio.isSelected();
		
		System.out.println(b1);
		
		WebElement dropdown=driver.findElement(By.id("dropdown-class-example"));
		
		Select s1= new Select(dropdown);
		
		s1.selectByVisibleText("Option1");
		
		boolean b2=dropdown.isSelected();
		System.out.println(b2);
		
		WebElement check=driver.findElement(By.xpath("//input[@id='checkBoxOption1']"));
		check.click();
		
		boolean b3=check.isSelected();
		System.out.println(b3);
		String  window=driver.getWindowHandle();
		
		System.out.println(window);
		
		driver.findElement(By.xpath("//a[text()='Open Tab']")).click();
		
		Set<String> windows=driver.getWindowHandles();
		
		System.out.println(windows);
		
		Iterator<String> it =windows.iterator();
		String child=it.next();
		
		String parent=it.next();
		
		driver.switchTo().window(child);
		
		WebElement alert=driver.findElement(By.xpath("//input[@id='alertbtn']"));
		alert.click();
		
		Alert a1=driver.switchTo().alert();
		
		a1.accept();
		
		JavascriptExecutor jar=(JavascriptExecutor)driver;
		jar.executeScript("window.scrollTo(0,1000)");
		
		WebElement mover=driver.findElement(By.xpath("//button[text()='Mouse Hover']"));
		
		Actions act=new Actions(driver);
		
		act.moveToElement(mover).build().perform();
		
		Thread.sleep(500);
		WebElement mouse=driver.findElement(By.xpath("//a[text()='Reload']"));
		mouse.click();
		String s4=mouse.getText();
		System.out.println(s4);
		
//		driver.quit();
		driver.close();

	}

}
