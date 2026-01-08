package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountPage extends BasePage {
	
	//Constructor
	public AccountPage(WebDriver driver){
		super(driver);	
	}
	
	//Locator
	@FindBy(xpath="//h2[normalize-space()='My Account']")
	WebElement lnk_MyAccount;
	
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Logout']")
	WebElement lnk_Logout;
	
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement lnk_MyAccHeader;
	//Action Methods
	public boolean isMyAccountDisplayed() {
		return (lnk_MyAccount.isDisplayed());
		
	}
	
	public void clickLogout() {
		lnk_Logout.click();
	}
	
	public void clickMyAccHeader() {
		lnk_MyAccHeader.click();
	}

}
