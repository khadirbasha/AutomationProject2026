package allwaystoScrollToPages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollTopages {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
//		driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
		driver.get("https://flagpedia.net/index");
		driver.manage().window().maximize();
		
		
		//1 scrolling by using pixel
		JavascriptExecutor jar=(JavascriptExecutor)driver;
//		
//		jar.executeScript("window.scrollBy(0,1000)");
		//scrolling page till find welement 
//		WebElement indiaflag=driver.findElement(By.xpath("//span[text()='India']"));
//		
//		jar.executeScript("arguments[0].scrollIntoView();",indiaflag);
//		System.out.println(indiaflag.getText());
		
		//scroll page till button
		jar.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		
		
	}

}
