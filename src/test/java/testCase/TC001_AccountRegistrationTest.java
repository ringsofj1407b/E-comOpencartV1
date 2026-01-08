package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	@Test(groups = {"Smoke","Regression", "Master"})
	public void verifyAcc_Registration() {
		
		
		logger.info("####### TC001 Execution have started #######");
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickAccRegister();
		
		RegistrationPage rp=new RegistrationPage(driver);
		rp.setFirstName(randomFirstName());
		rp.setLastName(randomLastName());
		rp.setEmail(randomEmail()+"@gmail.com");
		rp.setTelephone(randomTelephone());
		String pass=randomPassword();
		rp.setPassword(pass);
		rp.setConfirmPass(pass);
		rp.clickPolicy();
		rp.clickContinue();
		String regMsg=rp.accRegMsg();
		
		Assert.assertEquals(regMsg, "Your Account Has Been Created!");
		
	}

}
