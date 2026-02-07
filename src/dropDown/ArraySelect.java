package dropDown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ArraySelect {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		
		//System.setProperty("webdriver.chrome.driver.","C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
		Thread.sleep(500);
		driver.findElement(By.xpath("//span[text()='Leave']")).click();
		
		driver.findElement(By.xpath("//span[text()='Configure ']")).click();
		Thread.sleep(500);
		WebElement leave=driver.findElement(By.xpath("//a[text()='Leave Period']"));
		leave.click();
		System.out.println(leave.getText());
		
		WebElement months=driver.findElement(By.xpath("//div[@class='oxd-select-wrapper'][1]"));
		
		Select st= new Select(months);
		
		st.selectByValue("May");

	}

}
