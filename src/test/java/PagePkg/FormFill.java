package PagePkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FormFill {
	WebDriver driver;
	
	@FindBy(name="firstName")
	WebElement fname;
	
	@FindBy(name="lastName")
	WebElement lname;
	
	@FindBy(name="postalCode")
	WebElement zip;
	
	@FindBy(name="continue")
	WebElement continueBtn;
	
	@FindBy(name="finish")
	WebElement finishBtn;
	
	@FindBy(name="back-to-products")
	WebElement backBtn;
	
	@FindBy(id="react-burger-menu-btn")
	WebElement hamburger;
	
	@FindBy(xpath="//*[@id=\"logout_sidebar_link\"]")
	WebElement logoutBtn;
	
	public FormFill(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void enterValues(String first,String last,String code) {
		fname.sendKeys(first);
		lname.sendKeys(last);
		zip.sendKeys(code);
	}
	
	public void clk1() {
		continueBtn.click();	
		
	}
	
	public void clk2() {
		finishBtn.click();
		
	}
	
	public void clk3() {
		backBtn.click();	
	}
	
	public void clk4() {
		hamburger.click();;	
	}
	
	public void clk5() {
		logoutBtn.click();	
	}

}
