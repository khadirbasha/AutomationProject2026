package udemyAutomtionCourse;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practiceselenium {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
        
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\Selenium_Jar//chromedriver.exe");
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		driver.navigate().refresh();
		driver.navigate().back();
		Thread.sleep(1000);
		driver.navigate().forward();
	//How to maximize window	
		driver.manage().window().maximize();
	 
		//How to Set a size = We have 2 ways using setsize
		Dimension size = new Dimension(700, 809);
		driver.manage().window().setSize(size);    
		// driver.manage.window().setSize(new Dimension(700,809));
		
		//Hoe to set a position
		driver.manage().window().setPosition(new Point(400,350));
		
		//How to close browser
		driver.close();
		
		//How to Quit browser
		driver.quit();
		
				
		
	}

}

