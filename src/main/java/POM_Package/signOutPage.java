package POM_Package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericPackage.BaseClass;

public class signOutPage extends BaseClass {

	@FindBy(xpath="//img[@class='global-nav__me-photo evi-image ember-view']")private WebElement imgIcon;
	@FindBy(xpath="//a[normalize-space()='Sign out']") private WebElement signoutLink;
	
	public signOutPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getImgIcon() {
		return imgIcon;
	}

	public WebElement getSignoutLink() {
		return signoutLink;
	}
	
}
