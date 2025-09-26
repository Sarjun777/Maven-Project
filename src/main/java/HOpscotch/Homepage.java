package HOpscotch;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	
	WebDriver driver;
	
	@FindBy(xpath="//span[@class='float-right account-update']")
	WebElement Account;
	
	public void accounts() {
		Account.click();
	}
	
	@FindBy(xpath="(//a[.='Search'])[3]")
	WebElement search;
	
	public void searchfield() {
		search.click();
	}
	
	@FindBy(xpath="(//input[@type='search'])[3]")
	WebElement entersearch;
	
	public void entersearchfield() {
		entersearch.sendKeys("shirts"+Keys.ENTER);
	}
	
	@FindBy(xpath="(//span[@class='cart hide-for-small-only'])[2]")
	WebElement carticon;
	
	public void cart() {
		carticon.click();
		
	}


	
	public Homepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
}
