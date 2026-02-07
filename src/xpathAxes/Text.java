//package xpathAxes;
//
//import java.time.Duration;
//import java.util.List;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;
//
//public class RahuShettyWeb {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//
//		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Raison Bee\\Desktop\\ChromeDriver//chromedriver.exe");
//
//		WebDriver driver = new ChromeDriver();
//
//		driver.manage().window().maximize();
//		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//		boolean diplay = driver.findElement(By.xpath("//input[@value='radio1']")).isSelected();
//
//		driver.findElement(By.id("autocomplete")).sendKeys("ba");
//		
//		WebElement text=driver.findElement(By.xpath("//input[@id='autocomplete']"));
//		System.out.println(text.getText());)
//		List<WebElement> list = driver.findElements(By.xpath("//li[@class='ui-menu-item']"));
//
//		System.out.println("print all the auto suggesion:" + list.size());
//
//		for (WebElement autolist : list) {
//
//			if (autolist.getText().contains("Cuba")) {
//
//				autolist.click();
//				break;
//			}
//		}
//
//		WebElement dropdown = driver.findElement(By.id("dropdown-class-example"));
//		System.out.println(dropdown.getText());
//
//		Select set = new Select(dropdown);
//
//		List<WebElement> droplist = set.getOptions();
//
//		for (WebElement listdp : droplist) {
//
//			if (listdp.getText().contains("Option2")) {
//				listdp.click();
//				break;
//			}
//		}
//
//		WebElement l1 = driver.findElement(By.xpath("//input[@value='option3']"));
//		l1.click();
//		boolean b1 = l1.isSelected();
//		System.out.println(b1);
//
//		JavascriptExecutor jar = (JavascriptExecutor) driver;
//
//		jar.executeScript("window.scrollBy(0,500)");
//
//		List<WebElement> tableHeader = driver.findElements(By.xpath("//div[contains(@class,'tableFixHead')]//th"));
//
//		int countheader = tableHeader.size();
//		System.out.println(countheader);
//
//		for (WebElement theader : tableHeader) {
//
//			String tvalue = theader.getText();
//			System.out.println(tvalue);
//
//		}
//		System.out.println("======================================");
//		// table
//
//		List<WebElement> tablerow = driver.findElements(By.xpath("//div[contains(@class,'tableFixHead')]//tr"));
//
//		System.out.println("Print all the table rows:" + tablerow.size());
////        driver.quit();
//
//		for (WebElement rows : tablerow) {
//
//			if (rows.getText().contains("Bengaluru")) {
//
//				String rvalue = rows.getText();
//				System.out.println(rvalue);
//				break;
//			}
//		}
//		System.out.println("===============================");
//
//		// table data
//
//		List<WebElement> tdata = driver.findElements(By.xpath("//div[contains(@class,'tableFixHead')]//tr//td"));
//
//		System.out.println(tdata.size());
//
//		for (WebElement td : tdata) {
//
//			String tvalue = td.getText();
//			System.out.println(tvalue);
//			if (td.getText().contains("Postman")) {
//
//				td.getText();
//
//			}
//		}
//	}
//
//}
