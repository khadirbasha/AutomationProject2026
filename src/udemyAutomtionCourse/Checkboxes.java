package udemyAutomtionCourse;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkboxes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://testautomationpractice.blogspot.com/");
		 driver.manage().window().maximize();
		 JavascriptExecutor jar = (JavascriptExecutor)driver;
		    jar.executeScript("window.scrollTo(0,500)");
		  //select single checkbox by choice
		  //  driver.findElement(By.xpath("//input[@value='thursday']")).click();
		    
		    //select all checkboxes
		    //method 1
		    List<WebElement> checkboxes= driver.findElements(By.xpath("//input[@type=\"checkbox\" and contains(@id, 'day')]"));
		        System.out.println("Total no of checkboxes:"+checkboxes.size());
		        
		      
//		        for(int i=0; i<checkboxes.size(); i++) {
//		        	checkboxes.get(i).click();
//		        	
//		        }
		      //method 3
		        for(WebElement chbox:checkboxes) {
		        	//chbox.click();
		        	//chbox.getText();
		        	System.out.println(chbox.getAttribute("id"));

		        }
		       //select last 2 chechboxese
		        int totalcheckboxes = checkboxes.size();
//		        for(int i=totalcheckboxes-2; i<totalcheckboxes; i++) {
//		            checkboxes.get(i).click();
//		
		    //   select first 2 checkboxes
//		          for(int i=0; i<totalcheckboxes; i++) {
//		        	  if(i<2)
//		        {
//		        	checkboxes.get(i).click();	  
//		        }
//		        }
	           for(WebElement chbox:checkboxes) {
	        	 String  checkboxname = chbox.getAttribute("id");
	        	 if(checkboxname.equals("sunday") || checkboxname.equals("saturday")) {
	        		       chbox.click();
	        	 }
	        	 
	           }
	
	
	}    
	

}
