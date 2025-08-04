package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_loginDDT extends BaseClass {
	
@Test(dataProvider="loginData",dataProviderClass=DataProviders.class,groups="sanity")
public void loginDDt(String email,String password,String exp)  {
	try {
	logger.info("starting test");
	
	HomePage hm=new HomePage(driver);
	hm.myAccount();
	hm.login();
	LoginPage lp=new LoginPage(driver);
	logger.info("starting tc");
	lp.enterEmail(email);
	lp.enterPassword(password);
	lp.login();
	MyAccountPage mp=new MyAccountPage(driver);
	boolean target= mp.isMyAccountDisplayed();
	
	if(exp.equalsIgnoreCase("Valid")) {
		if(target==true) {
			Assert.assertTrue(true);
			mp.logout();
		}
	}if(exp.equalsIgnoreCase("InValid")) {
		if(target==false) {
			Assert.assertTrue(true);
			
		}
	}
	}
	catch(Exception e) {
		Assert.fail();
	}
}

}
