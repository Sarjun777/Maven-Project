package modulePackage.ProjectName;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	
	
	@FindBy(id="ap_email_login")
	WebElement email;
	
	@FindBy(xpath="//input[@class='a-button-input']")
	WebElement continuebtn;
	
	@FindBy(id="ap_password")
	WebElement password;
	
	@FindBy(id="signInSubmit")
	WebElement sigin;
	
	public void email()
	{
		email.sendKeys("9994891606");
		continuebtn.click();
	}
	public void pwd() throws InterruptedException {
		Thread.sleep(5000);
		password.sendKeys("sarjun2000");
		sigin.click();
	}
	
	public Loginpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	

}
