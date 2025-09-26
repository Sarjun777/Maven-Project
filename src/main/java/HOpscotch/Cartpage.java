package HOpscotch;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cartpage {
	
	WebDriver driver;
	
	@FindBy(xpath="(//button[@class=' btn  btn-primary '])[1]")
	WebElement proceedtocheckout;
	
	public void prceedtocheckout(){
		proceedtocheckout.click();
		
	}
	
	@FindBy(xpath="(//button[@class=' btn  btn-primary '])[1]")
	WebElement continuebutton;
	
	public void continuebtn(){
		continuebutton.click();
		
	}
	
	@FindBy(xpath="(//button[@class=' btn  btn-primary '])[1]")
	WebElement pay;
	
	public void paybtn(){
		pay.click();
		
	}
	
	
	

	
	public Cartpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

}
