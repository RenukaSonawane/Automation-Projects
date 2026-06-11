package POM_Package;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericPackage.BaseClass;
import GenericPackage.Flibrary;

public class jobPage extends BaseClass {
	@FindBy(xpath = "//span[text()='Jobs']")
	private WebElement JobsLink;
	@FindBy(xpath = "//input[contains(@id,'jobs-search-box-keyword-id-ember')]")
	private WebElement searchSkillTB;
	@FindBy(xpath = "//input[contains(@id,'jobs-search-box-location-id-ember')]")
	private WebElement SearchLocationTB;
//@FindBy(xpath="(//div[@class='presence-entity presence-entity--size-1']/../..//button[contains(@class,'msg-overlay-bubble-header')])[4]")private WebElement chatbox;
	@FindBy(xpath = "//*[name()='svg']/ancestor::button[@id='searchFilter_timePostedRange']")
	private WebElement datePostedDD;
	@FindBy(xpath = "//span[text()='Past 24 hours']")
	private WebElement past_24_hours;
	@FindBy(xpath = "(//span[text()='Past 24 hours']/ancestor::div[@class='artdeco-hoverable-content__shell']//span[@class='artdeco-button__text'])[2]")
	private WebElement datePostedResult;
	@FindBy(xpath = "//button[@id='searchFilter_experience']")
	private WebElement expLevelDD;

	/*
	 * @FindBy(xpath="//input[contains(@id,'experience')]']") private
	 * List<WebElement> selectExpLevel;
	 *
	 */
	@FindBy(xpath = "//span[text()='Internship']")
	private WebElement ExpLevel_Intern;
	@FindBy(xpath = "(//span[text()='Internship']/ancestor::div[@class='artdeco-hoverable-content__shell']//span[@class='artdeco-button__text'])[2]")
	private WebElement expLevelResult;
	@FindBy(xpath = "//button[@id='searchFilter_workplaceType']")
	private WebElement workplaceTypeDD;
	@FindBy(xpath = "//span[text()='Hybrid']/ancestor::p")
	private WebElement workplaceTypeHybrid;
	@FindBy(xpath = "//span[text()='On-site']/ancestor::div[@class='artdeco-hoverable-content__shell']")
	private WebElement workplaceTypeResult;
	@FindBy(xpath = "//button[text()='Easy Apply']")
	private WebElement easyApplyfilter;

	public jobPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getJobsLink() {
		return JobsLink;
	}

	public WebElement getSearchSkillTB() {
		return searchSkillTB;
	}

	public WebElement getSearchLocationTB() {
		return SearchLocationTB;
	}

	/*
	 * public WebElement getChatbox() { return chatbox; }
	 */

	public WebElement getDatePostedDD() {
		return datePostedDD;
	}

	public WebElement getPast_24_hours() {
		return past_24_hours;
	}

	public WebElement getDatePostedResult() {
		return datePostedResult;
	}

	public WebElement getExpLevelDD() {
		return expLevelDD;
	}

	/*
	 * public List<WebElement> getSelectExpLevel() { return selectExpLevel;
	 */

	public WebElement getExpLevel_Intern() {
		return ExpLevel_Intern;
	}

	public WebElement getExpLevelResult() {
		return expLevelResult;
	}

	public WebElement getWorkplaceTypeDD() {
		return workplaceTypeDD;
	}

	public WebElement getWorkplaceTypeHybrid() {
		return workplaceTypeHybrid;
	}

	public WebElement getWorkplaceTypeResult() {
		return workplaceTypeResult;
	}

	public WebElement getEasyApplyfilter() {
		return easyApplyfilter;
	}

	public void searchJob(String skill, String location) throws EncryptedDocumentException, IOException {
		searchSkillTB.sendKeys(skill);
		SearchLocationTB.clear();
		SearchLocationTB.sendKeys(location, Keys.ENTER);
	}

	/*
	 * public void experienceLevel() { ExpLevel_Intern.click();
	 * expLevelResult.click();
	 * 
	 * for(WebElement experience:selectExpLevel) { String
	 * text=experience.getAttribute("value"); int value=Integer.valueOf(text);
	 * if(value<=3 ) { experience.click(); Thread.sleep(10); }
	 * 
	 * if(text.equals("Internship")||text.equalsIgnoreCase("Entry level")||text.
	 * equalsIgnoreCase("Associate")) { experience.click();
	 * 
	 * System.out.println(experience); Thread.sleep(10); } }
	 * 
	 * 
	 * }
	 */
	public void workplaces() {
		workplaceTypeDD.click();
		workplaceTypeHybrid.click();
		workplaceTypeResult.click();
	}
}
