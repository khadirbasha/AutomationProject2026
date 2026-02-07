package udemyAutomtionCourse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Orangehrm {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		 System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 driver.manage().window().maximize();
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("admin123");
		 WebElement text =driver.findElement(By.xpath("//p[text()=\"Forgot your password? \"]"));
		 System.out.println(text.getText());
		 WebElement get=driver.findElement(By.xpath("//input[@ name=\"username\"]"));
		 System.out.println(get.getAttribute("name"));
		 driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		 Thread.sleep(2000);
//		 driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
//		 Thread.sleep(2000);
//		 driver.findElement(By.xpath("//a[text()='Logout']")).click();
		 driver.findElement(By.xpath("//li[@class='oxd-main-menu-item-wrapper'][2]"));
		 driver.close();
		
		 
		
	}
	

}
