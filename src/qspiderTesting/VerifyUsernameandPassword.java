package qspiderTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyUsernameandPassword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		
		int x2=driver.findElement(By.xpath("//input[@name='username']")).getLocation().getX();
		int x3=driver.findElement(By.xpath("//input[@name='password']")).getLocation().getX();
		
		if(x2==x3) {
			
			System.out.println("pass");
		}
		else {
			System.out.println("fail");
		}
			
		int w1=driver.findElement(By.xpath("//input[@name='username']")).getSize().getWidth();
		int w2=driver.findElement(By.xpath("//input[@name='password']")).getSize().getWidth();
		
		if(w1==w2) {
			System.out.println("pass");
		}
		else {
			System.out.println("fail");
		}

	}

}
