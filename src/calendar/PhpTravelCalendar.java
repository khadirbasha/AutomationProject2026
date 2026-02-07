package calendar;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PhpTravelCalendar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String month = "March 2019";
		String day = "10";

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.phptravels.net/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(By.xpath("//input[@id='departure']")).click();

		while (true) {

			String text = driver.findElement(By.xpath("//html/body/div[9]/div[1]/table/thead/tr[1]/th[2]")).getText();

			if (text.equals(month)) {

				break;
			} else {

				driver.findElement(By.xpath("//html/body/div[9]/div[1]/table/thead/tr[1]/th[3]")).click();
			}

		}

		driver.findElement(By.xpath("//div[9]//div[1]//table[1]//tbody[1]//tr//td[contains(text(),"+day+")]")).click();

//		driver.close();

	}

}
