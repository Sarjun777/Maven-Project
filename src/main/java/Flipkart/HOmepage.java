package Flipkart;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HOmepage {

	
	WebDriver driver;
	@FindBy(xpath="(//a[@class='_1TOQfO'])[1]")
	WebElement loginhoverover;
	
	public void loginhover(WebDriver driver)
	{
		Actions a=new Actions(driver);
		a.moveToElement(loginhoverover).perform();
	}	
	@FindBy(xpath="//span[.='Sign Up']")
	WebElement signin;
	
	public void signinbutton() {
		signin.click();
	}
	
	@FindBy(name="q")
	WebElement searchproduct;
	
	public void search() {
		searchproduct.sendKeys("shoes"+Keys.ENTER);;
	}
	
	
	
	@FindBy(xpath="	(//li[@class='AT0fUR'])[9]")
	WebElement logout;
	
	public void logout() {
		logout.click();
	}

	
	public HOmepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
}
