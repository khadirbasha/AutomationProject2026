package automationprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Orangehrmapp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
         ChromeDriver driver=new ChromeDriver();
         driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
         driver.manage().window().maximize();
         Thread.sleep(1000);
         System.out.println(driver.getTitle());
         driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
         driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
         Thread.sleep(2000);
//         driver.findElement(By.xpath("//button[text()=' Login ']")).click();
//         driver.findElement(By.xpath("//span[text()='Admin']")).click();
//         driver.findElement(By.xpath("//button[text()=' Add ']")).click();
         
         
         
	}

}
