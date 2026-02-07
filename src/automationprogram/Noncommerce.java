package automationprogram;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Noncommerce {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		WebElement username=driver.findElement(By.id("Email"));
		username.clear();
		username.sendKeys("admin@yourstore.com");
		WebElement pwd=driver.findElement(By.id("Password"));
		pwd.clear();
		pwd.sendKeys("admin");
		WebElement login=driver.findElement(By.xpath("//button[text()='Log in']"));
		login.click();
		System.out.println(login.getText());
		
	

	}

}
