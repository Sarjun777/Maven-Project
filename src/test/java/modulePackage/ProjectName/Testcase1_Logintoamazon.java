package modulePackage.ProjectName;


import org.testng.annotations.Test;

public class Testcase1_Logintoamazon extends BaseClass {
	
	
	@Test
	public void validcredentials() throws InterruptedException {
		Homepage homepage=new Homepage(driver);
		homepage.hoverover(driver);
		homepage.signin();
		
		Loginpage login=new Loginpage(driver);
		login.email();
		login.pwd();
	}

}
