package POM_Package;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericPackage.BaseClass;

public class chatBoxPage extends BaseClass {
	@FindBy(xpath="(//div[@class='presence-entity presence-entity--size-1']/../..//button[contains(@class,'msg-overlay-bubble-header')])[4]")
	private WebElement chatbox;
	public chatBoxPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getChatbox() {
		return chatbox;
	}

	public void messageBox()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",  chatbox);
	}
}
