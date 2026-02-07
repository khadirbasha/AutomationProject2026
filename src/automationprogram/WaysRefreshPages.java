package automationprogram;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WaysRefreshPages {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		//how many ways to enter the urls and how many ways to refresh the page

//		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
	    driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
	    driver.navigate().refresh();
	    

	}

}
