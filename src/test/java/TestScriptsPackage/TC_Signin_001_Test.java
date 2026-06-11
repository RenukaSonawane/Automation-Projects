package TestScriptsPackage;

import java.io.IOException;

import org.testng.annotations.Test;

import GenericPackage.BaseClass;
import GenericPackage.Flibrary;
import POM_Package.chatBoxPage;
import POM_Package.jobPage;
import POM_Package.signInPage;

public class TC_Signin_001_Test extends BaseClass {
	@Test
	public void validSignin() throws IOException, InterruptedException
	{
		Flibrary flib=new Flibrary();
      signInPage sign=new signInPage(driver);
      sign.getSigninLink().click();
      String email = flib.readExcelData(Excelfile_Path, "sheet1", 1, 0);
      String pwd=flib.readExcelData(Excelfile_Path, "sheet1", 1, 1);
      sign.signinCredentials(email, pwd);
      jobPage jp=new jobPage(driver);
      jp.getJobsLink().click();
      String skill=flib.readExcelData(Excelfile_Path, "sheet2", 1, 0);
      String location=flib.readExcelData(Excelfile_Path, "sheet2", 1, 1);
      jp.searchJob(skill, location);
      
      chatBoxPage chat=new chatBoxPage(driver);
      chat.messageBox();
      jp.getDatePostedDD().click();
      jp.getPast_24_hours().click();
      Thread.sleep(10);
      jp.getDatePostedResult().click();
	  jp.getExpLevelDD().click(); 
	  jp.getExpLevel_Intern().click();
	  Thread.sleep(10);
	  jp.getExpLevelResult().click();
	  jp.workplaces();
		 
     
	
}
} 