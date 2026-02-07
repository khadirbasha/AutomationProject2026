package xpathAxes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FaceBookXpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa");
		//this xpath axes called node s
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//write a xpath for facebook from registation to sing up travels
		
		String text=driver.findElement(By.xpath("//div[@id='reg_form_box']/child::div[11]/button")).getText();
		
		// write a xpath for a facebook sing up button to registation feld
		 String text1=driver.findElement(By.xpath("//button[@id='u_0_n_zM']/parent::*/parent::*/child::div[1]/div/div[1]")).getText();

	}

}
