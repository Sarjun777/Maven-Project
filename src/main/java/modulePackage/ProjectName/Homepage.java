package modulePackage.ProjectName;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	
	WebDriver driver;
	@FindBy(xpath="//a[@data-csa-c-slot-id='nav-link-accountList']")
	WebElement accountandlist;
	
	@FindBy(xpath="//span[.='Sign in']")
	WebElement signin;
	
	@FindBy(id="twotabsearchtextbox")
	WebElement Search;
	
	public void hoverover(WebDriver driver)
	{
		Actions a1=new Actions(driver);
		a1.moveToElement(accountandlist).perform();
	
	}
	
	public void signin() {
		signin.click();
	}
	
	public void searchproduct() {
		Search.sendKeys("Shoes"+Keys.ENTER);
	}
	public  Homepage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	

}
