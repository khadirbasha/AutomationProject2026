package actionandmouse;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FaceBookTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?locale=en_GB&display=page");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		driver.findElement(By.name("firstname")).sendKeys("Basha");
		driver.findElement(By.name("lastname")).sendKeys("Pinjari");
		driver.findElement(By.xpath("//input[@name='reg_email__']")).sendKeys("8029842341");
		driver.findElement(By.name("reg_passwd__")).sendKeys("basha@218");
		
		WebElement date=driver.findElement(By.id("day"));
		
		Select selectdate=new Select(date);
		
		selectdate.selectByIndex(11);
		WebElement moths=driver.findElement(By.id("month"));
		
		Select moth= new Select(moths);
		
		System.out.println(moths.getText());
		
		List<WebElement> option=moth.getOptions();
		
		for(WebElement allmonth:option) {
			
			if(allmonth.getText().equals("May")) {
				allmonth.click();
				break;
			}
		}
		
		WebElement year=driver.findElement(By.id("year"));
		System.out.println(year.getText());
		
		Select selectyear=new Select(year);
		
		selectyear.selectByValue("1993");
		
		WebElement female=driver.findElement(By.id("sex"));
		boolean b1=female.isSelected();
		System.out.println(b1);
		
		Thread.sleep(500);
		WebElement male=driver.findElement(By.xpath("//label[text()='Male']"));
		
		male.click();
		System.out.println(male.getText());
		boolean b2 =male.isSelected();
		Thread.sleep(500);
		WebElement custome=driver.findElement(By.xpath("//label[text()='Custom']"));
		custome.click();
		boolean b3=custome.isSelected();
		System.out.println(custome.getText());
		
		
		
		driver.close();
		
	}

}
