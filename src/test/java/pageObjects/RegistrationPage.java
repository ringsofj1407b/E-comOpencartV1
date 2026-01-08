package pageObjects;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage {
	
	WebDriver driver;
	
	//Constructor
	public RegistrationPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//Locators
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txt_fName;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txt_lName;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txt_email;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement txt_telephone;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txt_password;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement txt_confirmPass;
	
	@FindBy(xpath="//input[@type='checkbox']")
	WebElement chk_policy;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement btn_continue;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement accRegMsg;
	
	//Action Methods
	public void setFirstName(String name) {
		txt_fName.sendKeys(name);
	}
	
	public void setLastName(String name) {
		txt_lName.sendKeys(name);
	}
	
	public void setEmail(String email) {
		txt_email.sendKeys(email);
	}
	
	public void setTelephone(String tele) {
		txt_telephone.sendKeys(tele);
	}
	
	public void setPassword(String pass) {
		txt_password.sendKeys(pass);
	}
	
	public void setConfirmPass(String pass) {
		txt_confirmPass.sendKeys(pass);
	}
	
	public void clickPolicy() {
		chk_policy.click();
	}
	
	public void clickContinue() {
		btn_continue.click();
	}
	
	public String accRegMsg() {
		String msg=accRegMsg.getText();
		return msg;
	}
	
	
	
	
	

}
