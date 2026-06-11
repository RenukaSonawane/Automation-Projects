package POM_Package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericPackage.BaseClass;

public class signInPage extends BaseClass{
 @FindBy(partialLinkText="Sign in")private WebElement signinLink;
 @FindBy(id="username")private WebElement emailTB;
 @FindBy(id= "password") private WebElement pwdTB;
 @FindBy(xpath= "//button[contains(text(),'Sign in')]")private WebElement signInBth;
 
 public signInPage(WebDriver driver)
 {
	PageFactory.initElements(driver, this); 
 }

public WebElement getSigninLink() {
	return signinLink;
}

public WebElement getEmailTB() {
	return emailTB;
}

public WebElement getPwdTB() {
	return pwdTB;
}

public WebElement getSignInBth() {
	return signInBth;
}
 
public void signinCredentials(String email,String pwd)
{
	emailTB.sendKeys(email);
	pwdTB.sendKeys(pwd);
	signInBth.click();
}
 
}