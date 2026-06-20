package DWS_GeneralUtility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	public void maximizeWindow(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	
	

	public void implicitwait(WebDriver driver)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	
	
	public void explicitWait(WebDriver driver, WebElement element)
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void takeScreenShot(WebDriver driver) throws IOException {
				// Create timestamp
				String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
				
				//screenshot of web page
				TakesScreenshot ts = (TakesScreenshot) driver;
				File temp = ts.getScreenshotAs(OutputType.FILE);
				File perm = new File("./Screenshot/orderconfirm_"+timestamp+".png");
				FileHandler.copy(temp, perm);
	}
		
	}


