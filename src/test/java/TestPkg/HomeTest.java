package TestPkg;

import org.testng.Assert;
import org.testng.annotations.Test;



import BasePkg.BaseCls;

public class HomeTest extends BaseCls {
	
	@Test(priority = 1)
	public void headTxt() {
		test= extent.createTest("Head txt Verification");
		boolean heading= hp.verifyHeading();
		Assert.assertTrue(heading,"NOT DISPLAYED");
	}
	@Test(priority = 2)
	public void titleVerify() {
		test=extent.createTest("Title Verification");
		String expTitle=driver.getTitle();
		System.out.println(expTitle);
		String actTitle= hp.verifyTitle();
		Assert.assertEquals(expTitle, actTitle,"TITLE MISMATCH");
		
	}
	@Test(priority = 3)
	public void handleDropdown() {
		test=extent.createTest("Handle DropDown");
		hp.handleDropdown();
	}
	@Test(priority = 4)
	public void addToCartClick() {
		test=extent.createTest("AddToCart");
		hp.clickAddcart();
	}

}
