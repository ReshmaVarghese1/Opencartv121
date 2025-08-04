package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//i[@class='fa fa-user']")
	WebElement lnk_MyAccount;
	
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Register']")
	WebElement lnk_Register;
	
	
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")
	WebElement lnk_Login;
	
	
	public void myAccount() {
		lnk_MyAccount.click();
	}
	
	public void register() {
		lnk_Register.click();
	}
	
	public void login() {
		lnk_Login.click();
	}
	

}
