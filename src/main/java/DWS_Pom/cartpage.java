package DWS_Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cartpage {
	
	 WebDriver driver;
		
	 	public cartpage(WebDriver driver) 
		{
			this.driver= driver;
			PageFactory.initElements(driver, this);
		}
	 	
	 	
	@FindBy(id="checkout")
	private WebElement checkout;

	public WebElement getCheckout() {
		return checkout;
	}
	
	@FindBy(id="termsofservice")
	private WebElement TOS;
	
	
	public WebElement getTOS() {
		return TOS;
	}


	public void checkoutClick()
	{
		TOS.click();
		checkout.click();
	}
}
