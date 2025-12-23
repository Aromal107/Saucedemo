package TestPkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import BasePkg.BaseCls;

public class CartTest extends BaseCls {
	
	@Test(priority = 1)
	public void CartClick() {
		test=extent.createTest("Click Cart");
		cp.clickCart();
	}
	
	@Test(priority = 2)
	public void verify() {
		test=extent.createTest("Verify Presence");
		boolean head= cp.verifyYourCartTxt();
		Assert.assertTrue(head);
	}
	
	@Test(priority = 3)
	public void checkoutClick() {
		test=extent.createTest("Chechout");
		cp.clickCheckout();
	}

}
