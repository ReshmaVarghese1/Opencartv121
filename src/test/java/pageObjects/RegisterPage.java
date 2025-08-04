package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

	public RegisterPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement text_firstname;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement text_lastname;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement text_email;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement text_telephone;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement text_password;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement text_confirm;
	
	@FindBy(xpath="//input[@value='0']")
	WebElement checkbox_letter;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement btn_continue;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement chkdPolicy;
	
	public void inputFirstname(String string) {
		text_firstname.sendKeys(string);
	}
	
	public void inputLastname(String string) {
		text_lastname.sendKeys(string);
	}
	
	public void inputEmail(String string) {
		text_email.sendKeys(string);
	}
	
	public void inputTelephone(String string) {
		text_telephone.sendKeys(string);
	}
	
	public void inputPassword(String string) {
		text_password.sendKeys(string);
	}
	
	public void inputPasswordConfirm(String string) {
		text_confirm.sendKeys(string);
	}
	
	public void checkboxLetter() {
		checkbox_letter.click();
	}
	public void clickContinue() {
		btn_continue.click();
	}
	public void clickPolicy() {
		chkdPolicy.click();
	}
	
	public String msgConfirmation() {
		try{
			return msgConfirmation.getText();
		}
		catch(Exception e) {
			return e.getMessage();
		}
		 
		
	}

	

	
	
}
