package Hopscotchtestcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import HOpscotch.Accountspage;
import HOpscotch.Homepage;

public class TC_001_login extends baseclasshop {
	WebDriver driver;
	
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

	
	
	@Test
	public void loginvalidcredentials() throws InterruptedException {
		
		Homepage g1=new Homepage(driver);
		g1.accounts();
		
		Accountspage a1=new Accountspage(driver);
	//	wait.until(ExpectedConditions.urlContains("hopscotch"));
	Thread.sleep(2000);
		a1.signinbtn();
		Thread.sleep(2000);
		a1.enterno();
		a1.sendotpbtn();
		Thread.sleep(20000);
		a1.signoutbtn();
		
	}

}
