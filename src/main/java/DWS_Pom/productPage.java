package DWS_Pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class productPage {
	
	 WebDriver driver;
	
	 	public productPage(WebDriver driver) 
		{
			this.driver= driver;
			PageFactory.initElements(driver, this);
		}
		
	 	@FindBy(xpath="//img[@alt='Picture of TBlue Jeans']/../../..//input[@value='Add to cart']")
	 	private WebElement add1prod;	
	 	
	 	@FindBy(xpath="//img[@alt='Picture of TBlue Jeans']/../../..//input[@value='Add to cart']")
	 	private WebElement add2prod;
	 		 	

		@FindBy(xpath = "//span[.='Shopping cart']")
	 	private WebElement clickcart;

		public WebElement getAdd1prod() {
			return add1prod;
		}

		public WebElement getAdd2prod() {
			return add2prod;
		}


		
		
		public void  add1ProdtoCart()
		{
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(add1prod)).click();
			
			wait.until(ExpectedConditions.elementToBeClickable(clickcart)).click();
		}
		
		
		public void  add2ProdtoCart()
		{
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			wait.until(ExpectedConditions.elementToBeClickable(add1prod)).click();
			wait.until(ExpectedConditions.elementToBeClickable(add2prod)).click();
			
			wait.until(ExpectedConditions.elementToBeClickable(clickcart)).click();
		}
}
