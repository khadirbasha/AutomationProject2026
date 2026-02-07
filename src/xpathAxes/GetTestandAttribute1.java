package xpathAxes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTestandAttribute1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		//driver.findElement(By.xpath("//p[text()='Forgot your password? ']")).getText();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String text=driver.findElement(By.xpath("//p[text()='Username : Admin']")).getText();
		System.out.println(text);
		
		
		
		
		//System.out.println(text.getText());
		
		driver.close();
		
				
	}

}
