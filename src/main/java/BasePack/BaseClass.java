package BasePack;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import DWS_GeneralUtility.ExcelUtility;
import DWS_GeneralUtility.WebDriverUtility;
import DWS_GeneralUtility.javaUtility;
import DWS_GeneralUtility.propertyUtility;
import DWS_Pom.RegisterPage;

public class BaseClass {
	
public static WebDriver driver;
	
	//create a object for the utility
	propertyUtility putil = new propertyUtility();
	ExcelUtility eutil = new ExcelUtility();
	javaUtility jutil = new javaUtility();
	WebDriverUtility wutil = new WebDriverUtility();
	
	@BeforeSuite
	public void beforeSuite()
	{
		Reporter.log("connected to database");
	}
	
	@BeforeTest
	public void beforeTest()
	{
		Reporter.log("pre-conditions");
	}
	
	@org.testng.annotations.BeforeClass
	public void BeforeClass() throws Throwable
	{
		//Reading the data from properties file
		String BROWSER = putil.ReadDatafromPropertyUtility("Browser");
		
		// launch the browser
		if(BROWSER.equalsIgnoreCase("Chrome"))
		{
			ChromeOptions options = new ChromeOptions();
	        options.addArguments("--incognito");
			driver = new ChromeDriver(options);
		}
		else if(BROWSER.equalsIgnoreCase("Edge"))
		{
			driver = new EdgeDriver();
		}
		else
		{
			driver= new FirefoxDriver();
		}
		
		Reporter.log("Launch the browser successfully");
		wutil.maximizeWindow(driver);
		wutil.implicitwait(driver);
	}
		
	
	
		@BeforeMethod
		public void beforeMethod() throws Throwable 
		{ 
			String URL = putil.ReadDatafromPropertyUtility("Url"); 
			driver.get(URL); 
			
			//Reading the data from excel file 
			String Fn = eutil.ReadDataFromExcelFile("DemoWebShop", 1, 0); 
			String Ln = eutil.ReadDataFromExcelFile("DemoWebShop", 1, 1); 
			String Email = eutil.ReadDataFromExcelFile("DemoWebShop", 1, 2); 
			String Pw = eutil.ReadDataFromExcelFile("DemoWebShop", 1, 3); 
			String ConfirmPwd = eutil.ReadDataFromExcelFile("DemoWebShop", 1, 4); 
			
			//Reading the data from java utility
			int randomNo = jutil.getRandomNumberForEmail();
			Email = randomNo + Email;
			
			RegisterPage DWS =new RegisterPage(driver);
			
			DWS.getRegister().click();
			
			wutil.explicitWait(driver, DWS.getfemaleGender());
			
			DWS.personalDetailsForFemale(Fn, Ln, Email, Pw, ConfirmPwd);
		}
		
		@AfterMethod
		public void afterMethod() throws IOException
		{
			wutil.takeScreenShot(driver);
			try 
			{
				Thread.sleep(2000);
			    driver.findElement(By.xpath("//a[.='Log out']")).click();
			}
			catch(Exception e) 
			{
			    System.out.println("User not logged in");
			}
			
		}
		
		@AfterClass 
		public void afterclass() throws Throwable 
		{ 
			driver.quit(); 
			Reporter.log("closed the browser successfully"); 
		} 
		
		@AfterTest 
		public void afterTest() 
		{ 
			Reporter.log("post-conditions"); 
		} 	
		
		@AfterSuite
		public void afterSuite()
		{
			Reporter.log("Dis-connected to database");
		}
}
