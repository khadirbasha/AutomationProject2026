package dropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropGetOption {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
		
     WebDriver driver = new ChromeDriver();
     
     driver.get("https://demo.automationtesting.in/Register.html");
     
     driver.manage().window().maximize();
     
     
     WebElement skills=driver.findElement(By.id("Skills"));
     System.out.println(skills.getText());
     System.out.println(skills.getSize());
     
     JavascriptExecutor jar=(JavascriptExecutor)driver;
     
     jar.executeScript("window.scrollTo(0,500)");
     
     Select drops=new Select(skills);
     
     List<WebElement> option=drops.getOptions();
     
     for(WebElement list:option) {
    	 
    	 if(list.getText().contains("AutoCAD")) {
    		 
    		 list.click();
    		 break;
    	 }
     }
		
	}

}
