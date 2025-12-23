package TestPkg;

import org.testng.annotations.Test;

import BasePkg.BaseCls;

public class LoginTest extends BaseCls{
	
	@Test
	public void loginTest() throws Exception {
		test=extent.createTest("LOGIN TEST");
		lp.setValues("standard_user", "secret_sauce");
		
		lp.loginClick();
		Thread.sleep(3000);
	}
	

}
