package webTable;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HyrTutorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		

//    JavascriptExecutor jar=(JavascriptExecutor)driver;
//    jar.executeScript("winodw.scrollTo(0,500)");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//    
    JavascriptExecutor jar =(JavascriptExecutor)driver;
	  jar.executeScript("window.scrollTo(0,900)");
		
		
//		driver.close();
	  
	}

}
