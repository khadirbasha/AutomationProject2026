package dropDown;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHRMDrop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		
		driver.findElement(By.name("password")).sendKeys("admin123");
		
		WebElement login=driver.findElement(By.xpath("//button[text()=' Login '] "));
		login.click();
		System.out.println(login.getText());
		
		Thread.sleep(500);
		driver.manage().timeouts().pageLoadTimeout(60,TimeUnit.SECONDS);
		WebElement pim=driver.findElement(By.xpath("//span[text()='PIM']"));
		 pim.sendKeys(Keys.F5);
		System.out.println(pim.getText());
		
       pim.click();   
		
		
		
		

	}

}
