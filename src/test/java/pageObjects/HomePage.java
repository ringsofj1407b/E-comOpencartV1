package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	//Constructor
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	}
	
	//Locators
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement lnk_MyAcc;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement lnk_Register;
	
	@FindBy(xpath="//a[normalize-space()='Login']")
	WebElement lnk_Login;
	
	//Action Methods
	public void clickMyAccount() {
		lnk_MyAcc.click();
	}
	
	public void clickAccRegister() {
		lnk_Register.click();
	}
	
	public void clickLogin() {
		lnk_Login.click();
	}

}
