package testCase;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import pageObjects.AccountPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;


public class TC_002_LoginTest extends BaseClass {

	@Test(groups = {"Sanity","Regression", "Master"})
	public void verify_LoginTest() {
	
	logger.info("**** Execution of TC002 has Started ****");
	HomePage hp=new HomePage(driver);
	hp.clickMyAccount();
	hp.clickLogin();
	
	LoginPage lp=new LoginPage(driver);
	lp.setEmail(p.getProperty("email"));
	lp.setPassword(p.getProperty("pass"));
	lp.clickLogin();
	
	AccountPage ap=new AccountPage(driver);
	if(ap.isMyAccountDisplayed()) {
		assertTrue(true);
		driver.quit();
		logger.info("Test Case 002 Passed");
	}
	else {
		assertTrue(false);
		logger.info("Test Case 002 Failed");
	}
	
	
	
}
}
