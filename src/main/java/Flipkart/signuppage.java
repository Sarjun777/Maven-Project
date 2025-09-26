package Flipkart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class signuppage {
	
	
	@FindBy(xpath="//a[@class='QqFHMw twnTnD OD+dVw']")
	WebElement existinguserbtn;
	
	public void existinguserlogin() {
		existinguserbtn.click();
		}
	
	@FindBy(xpath="//input[@class='r4vIwl BV+Dqf']")
	WebElement enteremail;
	
	public void email() {
		enteremail.sendKeys("87sarjunfernando@gmail.com");
	}
	
	@FindBy(xpath="//button[@class='QqFHMw twnTnD _7Pd1Fp']")
	WebElement requestotp;
	
	public void requestotpbtn() {
		requestotp.click();
	}
	
	@FindBy(xpath="//button[@class='QqFHMw llMuju M5XAsp']")
	WebElement verify;
	
	public void verifybtn() {
		verify.click();
	}
	
	
	
	
	//button[@class='QqFHMw twnTnD _7Pd1Fp']
	
	public signuppage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

}
