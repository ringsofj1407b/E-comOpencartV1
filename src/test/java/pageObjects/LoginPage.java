package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	//Constructor
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//Locators
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txt_email;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txt_pass;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement btn_login;
	
	//Action Methods
	public void setEmail(String email) {
		txt_email.sendKeys(email);	
	}
	
	public void setPassword(String pass) {
		txt_pass.sendKeys(pass);
	}
	
	public void clickLogin() {
		btn_login.click();
	}

}
