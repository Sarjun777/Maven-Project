package HOpscotch;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Accountspage {
	
	WebDriver driver;
	
	@FindBy(xpath="//button[.='SIGN IN']")
	WebElement signin;
	
	public void signinbtn() {
		signin.click();
	}
	
	
	@FindBy(name="phoneNo")
	WebElement mobileno;
	
	public void enterno() {
		mobileno.sendKeys("9994891606");
	}
	
	
	@FindBy(xpath="//input[@value='SEND OTP']")
	WebElement sendotp;
	
	public void sendotpbtn() {
		sendotp.click();
	}
	
	@FindBy(xpath="//div[.='Sign out']")
	WebElement signout;
	
	public void signoutbtn() {
		signout.click();
	}
	
	
	
	//input[@value='SEND OTP']
	
	

	public Accountspage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}

}
