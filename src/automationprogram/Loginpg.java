package automationprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Loginpg {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
       /* System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        System.out.println(driver.getPageSource());
        driver.close();*/
        driver.findElement(By.xpath("//a[text()=\"Create new account\"]")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@name=\"firstname\"]")).sendKeys("reshu");
        Thread.sleep(2000);
        driver.findElement(By.name("lastname")).sendKeys("raisu");
        Thread.sleep(2000);
        driver.findElement(By.name("reg_email__")).sendKeys("8310995509");
        Thread.sleep(2000);
        driver.findElement(By.id("password_step_input")).sendKeys("83109");
        Thread.sleep(2000);
        WebElement e=driver.findElement(By.xpath("//select[@title=\"Day\"]"));
        Select s= new Select(e);
        s.selectByValue("30");
        Thread.sleep(2000);
        WebElement e1=driver.findElement(By.id("month"));
        Select se= new Select(e1);
        se.selectByVisibleText("Nov");
        WebElement year=driver.findElement(By.id("year"));
        Select s1 = new Select(year);
        s1.selectByValue("2020");
        
        Thread.sleep(2000);
        driver.quit();
	}

}
