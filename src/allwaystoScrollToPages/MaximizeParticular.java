package allwaystoScrollToPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MaximizeParticular {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		///driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
		driver.get("https://flagpedia.net/index");
		driver.manage().window().maximize();
		driver.manage().window().minimize();
		
	}

}
