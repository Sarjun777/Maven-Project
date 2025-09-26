package Hopscotchtestcases;

import java.util.Iterator;
import java.util.Set;

import org.testng.annotations.Test;

import HOpscotch.Homepage;
import HOpscotch.productspage;

public class TC_003_addtocart extends baseclasshop {
	
	

		
		@Test
		public void cart() throws InterruptedException {
			
			Homepage g1=new Homepage(driver);
			g1.searchfield();
			g1.entersearchfield();
			productspage p1=new productspage(driver);
			Thread.sleep(5000);
			p1.selectfirstproduct();
			p1.selectsizeofproduct(driver);
			p1.addcart();
			
			
		
		
			
			
		
	}

}
