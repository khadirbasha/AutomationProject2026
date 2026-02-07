package xpathAxes;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AutoSuggestion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().window().minimize();
		driver.get("https://www.google.com/");

		driver.findElement(By.name("q")).sendKeys("Selenium ");
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		List<WebElement> list = driver.findElements(By.xpath("//li[@class='sbct PZPZlf']//span"));

		System.out.println("print all the suggession:" + list.size());

		for (WebElement suggestion : list) {

			if (suggestion.getText().contains(" python")) {

				suggestion.click();
				break;
			}

		}
		
		 
		  

	}

}
