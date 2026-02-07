package automationprogram;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		driver.manage().window().maximize();

		WebElement dropDown = driver.findElement(By.id("dropdown-class-example"));

		Select st = new Select(dropDown);

//		st.selectByVisibleText("Option2");

		List<WebElement> options = st.getOptions();

		// using for each loop

		for (WebElement alldrop : options) {

			if (alldrop.getText().equals("Option3")) {

				alldrop.click();

			}
		}
		
		Thread.sleep(3000);
		driver.close();

	}

}
