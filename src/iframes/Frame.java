package iframes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
         WebDriver driver = new ChromeDriver();
         
         
         driver.manage().window().maximize();
         driver.get("https://ui.vision/demo/webtest/frames/");
         
        WebElement frame1= driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
        
        driver.switchTo().frame(frame1);
        
        driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("frame1");
        
        //back to the frame 
        
        driver.switchTo().defaultContent();
        
       //frame2
        WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
        
        driver.switchTo().frame(frame2);
        
        driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("frame2");
        
        driver.switchTo().defaultContent();
        
        
        //frame3
        
        WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
        
        driver.switchTo().frame(frame3);
        
        driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("frame3");
        
        driver.switchTo().frame(frame3);
        
        //framenested
        
        driver.switchTo().frame(0);
        
        
        
	}

}
