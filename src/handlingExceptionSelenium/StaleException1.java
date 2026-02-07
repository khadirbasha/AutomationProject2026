package handlingExceptionSelenium;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleException1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		driver.get(driver.getCurrentUrl());
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		WebElement username = driver.findElement(By.name("username"));

		username.sendKeys("Admin");

		WebElement password = driver.findElement(By.name("password"));

		password.sendKeys("admin123");

		driver.navigate().refresh();

//        username.sendKeys("Admin");
//        password.sendKeys("admin123");

		try {
			username.sendKeys("Admin");
			
		}

		catch (StaleElementReferenceException a) {

			username = driver.findElement(By.name("username"));
			username.sendKeys("Admin");
			password = driver.findElement(By.name("password"));

			password.sendKeys("admin123");
			
		}

		//driver.close();
	}

}
