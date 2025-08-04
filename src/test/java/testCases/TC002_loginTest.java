package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_loginTest extends BaseClass {

	@Test(groups="sanity")
	public void login() {
		try {
		HomePage hm=new HomePage(driver);
		hm.myAccount();
		hm.login();
		LoginPage lp=new LoginPage(driver);
		logger.info("starting tc");
		lp.enterEmail(p.getProperty("email"));
		lp.enterPassword(p.getProperty("password"));
		lp.login();
		
		MyAccountPage mp=new MyAccountPage(driver);
		Assert.assertEquals(true, mp.isMyAccountDisplayed());}
		catch(Exception e) {
			Assert.fail();
		}
		logger.info("finished test");
		
	}
	
}
