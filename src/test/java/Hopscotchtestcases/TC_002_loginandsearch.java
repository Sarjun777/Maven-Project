package Hopscotchtestcases;

import org.testng.annotations.Test;

import HOpscotch.Accountspage;
import HOpscotch.Homepage;

public class TC_002_loginandsearch extends baseclasshop {
	
	@Test
	
	public void loginnsearch() throws InterruptedException {
		
		Homepage g1=new Homepage(driver);
		g1.accounts();
		
		Accountspage a1=new Accountspage(driver);
		Thread.sleep(2000);
		a1.signinbtn();
		Thread.sleep(2000);
		a1.enterno();
		a1.sendotpbtn();
		
		Thread.sleep(20000);
		
		g1.searchfield();
		g1.entersearchfield();
		Thread.sleep(2000);
		g1.accounts();
		Thread.sleep(3000);
		a1.signoutbtn();
	}

}
