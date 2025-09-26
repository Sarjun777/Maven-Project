package Hopscotchtestcases;

import org.testng.annotations.Test;

import HOpscotch.Accountspage;
import HOpscotch.Cartpage;
import HOpscotch.Homepage;
import HOpscotch.productspage;

public class TC_004_paymentpage extends baseclasshop {
	
	
	@Test
	public void paymentpage() throws InterruptedException {
		
		Homepage g1=new Homepage(driver);
		g1.searchfield();
		g1.entersearchfield();
		productspage p1=new productspage(driver);
		Thread.sleep(5000);
		p1.selectfirstproduct();
		p1.selectsizeofproduct(driver);
		p1.addcart();
		
		Thread.sleep(5000);
		p1.All();
		
g1.accounts();
		
		Accountspage a1=new Accountspage(driver);
		Thread.sleep(2000);
		a1.signinbtn();
		Thread.sleep(2000);
		a1.enterno();
		a1.sendotpbtn();
		Thread.sleep(20000);
		g1.cart();
		
		Cartpage c1=new Cartpage(driver);
		Thread.sleep(5000);
		c1.prceedtocheckout();
		Thread.sleep(5000);
		c1.continuebtn();
		Thread.sleep(5000);
		c1.paybtn();
		
		
	}
	
		

}
