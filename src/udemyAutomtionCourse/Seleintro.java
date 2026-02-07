package udemyAutomtionCourse;

import org.openqa.selenium.chrome.ChromeDriver;

public class Seleintro {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
        
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Raison Bee\\Desktop\\ChromeDriver\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		
		
		driver.close();
		     
	}
	

}
