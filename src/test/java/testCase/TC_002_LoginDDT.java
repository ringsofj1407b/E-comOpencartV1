package testCase;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC_002_LoginDDT extends BaseClass {
	
	@Test(dataProvider = "loginData", dataProviderClass=DataProviders.class, groups = "dataDriven")
	public void verify_LoginTest(String email, String pass, String res) {
		
		try {
		logger.info("**** Execution of TC002 has Started ****");
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pass);
		lp.clickLogin();
		
		//valid-- success -- pass -- logout
		//		  not success -- fail
		//Invalid -- success -- fail
		//    	     not success -- pass
		AccountPage ap=new AccountPage(driver);
		
		if(res.equalsIgnoreCase("valid")) {
			
			if(ap.isMyAccountDisplayed()==true) {
				ap.clickMyAccHeader();
				Assert.assertTrue(true);					
				ap.clickLogout();
			}
			else {
				Assert.assertTrue(false);
			}
		}
		if(res.equalsIgnoreCase("Invalid")) {
			
			if(ap.isMyAccountDisplayed()==true) {
				ap.clickMyAccHeader();
				ap.clickLogout();
				Assert.assertTrue(false);
			}
			else {
				Assert.assertTrue(true);
			}
		}
			
	

	}
		catch(Exception e) {
			Assert.fail();
			}	
		logger.info("**** Execution of TC002 is Completed****");
		
}
	
}
	

