package modulePackage.ProjectName;

import org.testng.annotations.Test;

public class TestCAse2_loginandsearch extends BaseClass {
	
	@Test
	public void searching() throws InterruptedException {
		
	
	Homepage homepage=new Homepage(driver);
	homepage.hoverover(driver);
	homepage.signin();
	
	Loginpage login=new Loginpage(driver);
	login.email();
	login.pwd();
	
	homepage.searchproduct();
	}

}
