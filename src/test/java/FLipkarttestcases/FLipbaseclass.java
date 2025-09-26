package FLipkarttestcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class FLipbaseclass {
	
WebDriver driver;
	
	@BeforeMethod
	public void launch() throws InterruptedException {
		
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(5000);
	}
	
	@AfterMethod
	public void quit() throws InterruptedException {
		Thread.sleep(10000);
		driver.quit();
		
	}
	
	

}
