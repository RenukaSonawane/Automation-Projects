package GenericPackage;


import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import POM_Package.signOutPage;

public class BaseClass implements IautoConstant{
public static WebDriver driver;
public Flibrary flib;
	@BeforeClass
	public void browserSetup() throws IOException
	{
		 flib=new Flibrary();
		String browserValue = flib.readPropertyData(Prop_Path, "browser1");
		if(browserValue.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browserValue.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(browserValue.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
		}
		else
		{
			System.out.println("invalid browser");
		}
		
	}
	@AfterClass
	public void tearDownBrowser() 
	{
		//driver.quit();
	}
	@BeforeMethod
	public void signIn() throws IOException
	{
		String url = flib.readPropertyData(Prop_Path, "url");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get(url);
	}
	@AfterMethod
	public void signOutApplication()
	{
		signOutPage sout=new signOutPage(driver);
		
	   
	}
}
