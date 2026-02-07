package allwaystoScrollToPages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://flagpedia.net/index#google_vignette");
//		driver.close();
		driver.manage().window().maximize();
		WebElement cuba=driver.findElement(By.xpath("//span[text()='Cuba']"));
		
		JavascriptExecutor jar=(JavascriptExecutor)driver;
		jar.executeScript("arguments[0].scrollIntoView();",cuba);
		System.out.println(cuba.getText());
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		cuba.click();
		
		driver.navigate().back();

		
		;
	}

}
