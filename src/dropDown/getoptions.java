package dropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class getoptions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.get("https://admin-demo.nopcommerce.com/Admin/Order/List");
		
		driver.manage().window().maximize();
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		WebElement login=driver.findElement(By.xpath("//button[text()='Log in']"));
		System.out.println(login.getText());
		
		login.click();
		
		driver.findElement(By.xpath("//i[@class='nav-icon far fa-dot-circle']//following-sibling::p[text()=' Orders']")).click();
		
		WebElement gettitle=driver.findElement(By.xpath("//h1[@class='float-left']"));
		
		System.out.println(gettitle.getText());
		
		WebElement allcountry=driver.findElement(By.xpath("//select[@id='BillingCountryId']"));
		
		System.out.println(allcountry.getText());
		Select st = new Select(allcountry);
		
		
		
		List<WebElement>country=st.getOptions();
		
		
		
		for(WebElement option:country) {
			
			if(option.getText().equals("Angola")){
				
				option.click();
				break;
				
			}
			
			
		
		}
		
		


		
		
	}

}
