package HOpscotch;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class productspage {
	WebDriver driver;
	
	@FindBy(xpath="(//a[@class='product-card-anchor'])[2]")
	WebElement selectproduct;
	
	public void selectfirstproduct(){
		selectproduct.click();
	}
	
	
	@FindBy(xpath="//div[@class='css-7axash']")
	WebElement selectsize;
	
	public void selectsizeofproduct(WebDriver driver){
		Set<String> windows=driver.getWindowHandles();
		System.out.println(windows);
	
		Iterator <String> i1=windows.iterator();
		String PC=i1.next();
		String CC=i1.next();
		
		
		System.out.println(PC);
		System.out.println(CC);
		
		driver.switchTo().window(CC);
		
		selectsize.click();
		
		WebElement sizze=driver.findElement(By.xpath("(//div[@class='css-1cpc728'])[1]"));
		sizze.click();
	}
	
	@FindBy(xpath="//button[.='ADD TO CART']")
	WebElement addtocart;
	
	public void addcart() {
		addtocart.click();
	}
	
	@FindBy(xpath="//span[@class='css-1k8bek9']")
	WebElement all;
	
	public void All() {
		all.click();
	}
	
	//span[@class='css-1k8bek9']
	
	public productspage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}

}
