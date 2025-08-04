package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txt_Email;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txt_Password;
	
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement lnk_Login;
	
	
	public void enterEmail(String s) {
		txt_Email.sendKeys(s);
	}
	
	public void enterPassword(String s) {
		txt_Password.sendKeys(s);
	}
	
	public void login() {
		lnk_Login.click();
	}
	

}
