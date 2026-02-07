package tagsA;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alltagas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		


	
		driver.manage().window().maximize();
		driver.get("https://www.w3schools.com/spaces/index.php");
		
		List<WebElement> totallink=driver.findElements(By.tagName("//a"));
		
		int countlink=totallink.size();
		
		System.out.println(countlink);
		
		for(int i=0;i<countlink;i++) {
			
			WebElement l1=totallink.get(i);
			String text=l1.getText();	
			
			System.out.println(text);
		}

		driver.close();
	}
	

}
