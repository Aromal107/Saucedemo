package TestPkg;

import org.testng.annotations.Test;

import BasePkg.BaseCls;

public class FormFillTest extends BaseCls{
	
	@Test(priority = 1)
	public void fillUp() throws Exception {
		test=extent.createTest("FormFill");
		ff.enterValues("Aromal", "Dileep", "682006");
		Thread.sleep(1000);
	}
	
	@Test(priority = 2)
	public void clk() throws Exception {
		test=extent.createTest("Click Buttons");
		ff.clk1();
		Thread.sleep(1000);
		ff.clk2();
		Thread.sleep(1000);
		ff.clk3();
		Thread.sleep(1000);
		ff.clk4();
		Thread.sleep(1000);
		ff.clk5();
		
	}

}
