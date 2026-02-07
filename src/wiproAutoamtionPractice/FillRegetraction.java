package wiproAutoamtionPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
//import io.github.bonigarcia.wdm.WebDriverManager;

public class FillRegetraction {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stube
		
		//System.setProperty("webdriver.driver.chromedriver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		//WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Pinjari");
		Thread.sleep(500);
		driver.findElement(By.xpath("//input[@ng-model='LastName']")).sendKeys("Khadir");
		driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("Marathahalli,Bangalore");
		
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("khadir@gmail.com");
		driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("428094832");
		
		WebElement gender=driver.findElement(By.xpath("//input[@value='Male']"));
		gender.click();
		boolean b1=gender.isSelected();
		System.out.println(b1);
		
		WebElement hobbies=driver.findElement(By.xpath("//input[@value='Cricket']"));
		
		hobbies.click();
		System.out.println(hobbies.isSelected());
		
		WebElement language =driver.findElement(By.id("msdd"));
		
		Select st = new Select(language);
		
		st.selectByIndex(0);
		
		
		
		
		
		
		driver.close();
	}

}
