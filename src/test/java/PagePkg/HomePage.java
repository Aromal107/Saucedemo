package PagePkg;


import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[1]/div[2]/div")
	WebElement headingTxt;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")
	WebElement dropdown;
	
	@FindBy(xpath = "//button[contains(@id,'add-to-cart')]")
	List<WebElement> addToCartButtons;

	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	public boolean verifyHeading() {
		return headingTxt.isDisplayed();
	}
	
	public String verifyTitle() {
		return driver.getTitle();
	}
	
	public void handleDropdown() {
		Select drop_down= new Select(dropdown);
		drop_down.selectByIndex(2);
	}
	
	public void clickAddcart() {
	    for (WebElement btn : addToCartButtons) {
	        btn.click();
	    }
	}


}
