package dropDown;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HRMOrange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		
		WebElement login=driver.findElement(By.xpath("//button[text()=' Login ']"));
		
		System.out.println(login.getText());
		login.sendKeys(Keys.ENTER);
		
//		WebDriverWait wt=new WebDriverWait(30, driver);
//		
//		wt
		
		WebElement pim=driver.findElement(By.xpath("//span[text()='PIM']"));
		System.out.println(pim.getText());
		
		pim.click();
		
		WebElement name=driver.findElement(By.xpath("//label[text()='Employee Name']//parent::div//following-sibling::div//input[@placeholder='Type for hints...']"));
		
		name.sendKeys("Basha");
		
		WebElement id=driver.findElement(By.xpath("//label[text()='Employee Id']//parent::div//following-sibling::div//input[@class='oxd-input oxd-input--active']"));
		
		id.sendKeys("26190383");
		
		WebElement status=driver.findElement(By.xpath("//label[text()='Employment Status']//parent::div//following-sibling::div//div[@class='oxd-select-wrapper']"));
		
		
		Select st= new Select(status);
		
		List<WebElement> alloption=st.getOptions();
		
		for(WebElement option:alloption) {
			
			option.getText().equals("Full-Time Contract");
			
			option.click();
			break;
		}
		
	}

}
