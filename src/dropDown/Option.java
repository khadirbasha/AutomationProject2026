package dropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Option {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().window().maximize();
		
		WebElement dropdown=driver.findElement(By.id("dropdown-class-example"));
		
		System.out.println(dropdown.getText());
		
		Select st= new Select(dropdown);
		
//		st.selectByVisibleText("Option1");
		
		List<WebElement> option=st.getOptions();
		
		for(WebElement getoption:option)
		{
			
			if(getoption.getText().equals("India"));
			getoption.click();
			break;
			
		}

	}

}
