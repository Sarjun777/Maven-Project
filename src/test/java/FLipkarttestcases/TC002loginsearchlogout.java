package FLipkarttestcases;

import org.testng.annotations.Test;

import Flipkart.HOmepage;
import Flipkart.signuppage;

public class TC002loginsearchlogout extends FLipbaseclass {
	
	@Test
	public void validcredentials() throws InterruptedException {
		
		HOmepage h1=new HOmepage(driver);
		
		h1.loginhover(driver);
		
		h1.signinbutton();
		
		signuppage s1=new signuppage(driver);
		s1.existinguserlogin();
		s1.email();
		s1.requestotpbtn();
		Thread.sleep(20000);
		h1.search();
		//s1.verifybtn();
		Thread.sleep(10000);
		h1.loginhover(driver);
		h1.logout();
		
	}
	


}
