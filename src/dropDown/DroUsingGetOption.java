package dropDown;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DroUsingGetOption {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		//get method is user complete page loaded 
		
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		driver.manage().window().maximize();
		
		WebElement email=driver.findElement(By.id("Email"));
		
		WebElement password=driver.findElement(By.id("Password"));
		
		email.clear();
		password.clear();
		email.sendKeys("admin@yourstore.com");
		password.sendKeys("admin");
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		
		WebElement login=driver.findElement(By.xpath("//button[text()='Log in']"));
		login.sendKeys(Keys.ENTER);
		System.out.println(login.getText());
		
		Thread.sleep(500);
		
		WebElement catalog=driver.findElement(By.xpath("//a[@class='nav-link active']//i[@class='right fas fa-angle-left ']"));
		catalog.sendKeys(Keys.F5);
		catalog.sendKeys(Keys.ENTER);
        driver.findElement(By.xpath("//p[text()=' Products']")).click();
	}

}
