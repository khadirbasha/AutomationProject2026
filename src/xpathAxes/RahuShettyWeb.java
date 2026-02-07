package xpathAxes;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class RahuShettyWeb {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		boolean diplay = driver.findElement(By.xpath("//input[@value='radio1']")).isSelected();

		driver.findElement(By.id("autocomplete")).sendKeys("ba");
		
		WebElement text=driver.findElement(By.xpath("//input[@id='autocomplete']"));
		
		System.out.println(text.getText());
		
	}

}
