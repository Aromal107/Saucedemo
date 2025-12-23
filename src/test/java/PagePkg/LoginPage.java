package PagePkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	@FindBy (name="user-name")
	WebElement username;
	
	@FindBy (name="password")
	WebElement password;
	
	@FindBy (name="login-button")
	WebElement loginbtn;
	
	public LoginPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setValues(String name,String pass) {
		username.sendKeys(name);
		password.sendKeys(pass);
	}
	
	public void loginClick() {
		loginbtn.click();
	}

}
