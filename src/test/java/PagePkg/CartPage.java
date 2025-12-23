package PagePkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	WebDriver driver;
	
	@FindBy (xpath="//*[@id=\"shopping_cart_container\"]/a/span")
	WebElement addToCart;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
	WebElement yourCartTxt;
	
	@FindBy(name="checkout")
	WebElement checkout;
	
	public CartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void clickCart() {
		addToCart.click();
	}
	
	public boolean verifyYourCartTxt() {
		return yourCartTxt.isDisplayed();
	}
	
	public void clickCheckout() {
		checkout.click();
	}

}
