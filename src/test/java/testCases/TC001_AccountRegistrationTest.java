package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

	
  
    @Test(groups="sanity")
	public void verifyAccountRegistration() throws InterruptedException {
    	try {
		HomePage hm=new HomePage(driver);
		hm.myAccount();
		hm.register();
		logger.info("enter register page");
		RegisterPage rp=new RegisterPage(driver);
		rp.inputFirstname(randomString().toUpperCase());
		rp.inputLastname(randomString().toUpperCase());
		String password=randomAlphaNumeric();
		rp.inputPassword(password);
		rp.inputPasswordConfirm(password);
		rp.inputTelephone(randomNumber());
		rp.inputEmail(randomString()+"@gmail.com");
		
		rp.checkboxLetter();
		rp.clickPolicy();
		
		rp.clickContinue();
		logger.info("clicked continue");
		Assert.assertEquals(rp.msgConfirmation(),"Your Account Has Been Created!");
}
    	catch(Exception e) {
    		logger.error("test failed");
    	}

		
	}
    
   
}
