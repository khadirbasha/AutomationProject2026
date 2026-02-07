package xpathAxes;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathAll {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa");
		//this xpath axes called node s
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	String  text=driver.findElement(By.xpath("//a[contains(text(),'Asahi India Glass')]//self::a")).getText();
	
	System.out.println(text);
	
	//parent
	
	String  textparent=driver.findElement(By.xpath("//a[contains(text(),'Asahi India Glass')]/parent::td")).getText();

	
	 System.out.println(textparent);
	 
	 //child under 

	 List<WebElement> childelement=driver.findElements(By.xpath("//a[contains(text(),'Asahi India Glass')]/ancestor::tr/child::td"));
	 
	 System.out.println(childelement.size());
	 
	 //ancestor
	 
	 String text1=driver.findElement(By.xpath("//a[contains(text(),'Asahi India Glass')]/ancestor::tr")).getText();
	 
	 System.out.println(text1);
	 
	 //Desendat
	 List<WebElement> desendant=driver.findElements(By.xpath("//a[contains(text(),'Asahi India Glass')]/ancestor::tr/descendant::td"));
	 
	 System.out.println(desendant.size());
	 
	 //following
	 
	 
	 List<WebElement> allnode=driver.findElements(By.xpath("//a[contains(text(),'Asahi India Glass')]/ancestor::tr//following::tr"));
	 
	 System.out.println("text"+allnode);
	 // following-sibling
	 List<WebElement> sibling=driver.findElements(By.xpath("//a[contains(text(),'Asahi India Glass')]/ancestor::tr//following-sibling::tr"));
	 
	 System.out.println("print all the sibling:"+sibling.size());
	 
	 //preceding and preceding sibling
	 
	 List<WebElement> preceding=driver.findElements(By.xpath("//a[contains(text(),'Ion Exchange (India)')]//ancestor::tr/preceding::tr"));
	 System.out.println(preceding.size());
	 //preceding-sbiling
	 List<WebElement> precedingsibling=driver.findElements(By.xpath("//a[contains(text(),'Ion Exchange (India)')]//ancestor::tr/preceding-sibling::tr"));
	 System.out.println(precedingsibling.size());
//	 driver.quit();
	 

	 
	}

}
