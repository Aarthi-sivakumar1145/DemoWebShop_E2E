package DWS_Pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class checkout  {
	
	WebDriver driver;
	
	public checkout(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	//country
		@FindBy(id="BillingNewAddress_CountryId")
	    private WebElement countryDropdown;

	    public WebElement getCountryDropdown()
	    {
			return countryDropdown;
		}
	    
		public void selectCountry(String country) 
	    {
			 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			 wait.until(ExpectedConditions.elementToBeClickable(countryDropdown));
	         Select sel = new Select(countryDropdown);
	         sel.selectByVisibleText(country);
	    }
		
		
	//city	
		@FindBy(id="BillingNewAddress_City")
		private WebElement city;

		public WebElement getCity() 
		{
			return city;
		}
		
		
	//Address1
		@FindBy(id="BillingNewAddress_Address1")
		private WebElement Address1;

		public WebElement getAddress1() 
		{
			return Address1;
		}
		
	//Address2
		@FindBy(name="BillingNewAddress.Address2")
		private  WebElement Address2;
		
		public WebElement GetAddress2()
		{
			return Address2;
		}
		
	//Zipcode
		@FindBy(id="BillingNewAddress_ZipPostalCode")
		private WebElement Zipcode;

		public WebElement GetZipcode() {
			return Zipcode;
		}
		
	//phone number
		@FindBy(id="BillingNewAddress_PhoneNumber")
		private WebElement phno;

		public WebElement GetPhno() {
			return phno;
		}
		
		
	//continue
		@FindBy(xpath = "//div[@id='billing-buttons-container']/..//input[@title='Continue']")
		private WebElement continuebtn;
		
		
		public WebElement getContinuebtn() 
		{
			return continuebtn;
		}

	
	//method declaration statement
		public void BillingAdd(String City, String Add1, String Add2, String postalcode, String phoneno ) 
		{
			getCity().sendKeys(City);
			getAddress1().sendKeys(Add1);
			GetAddress2().sendKeys(Add2);
			GetZipcode().sendKeys(postalcode);
			GetPhno().sendKeys(phoneno);
			getContinuebtn().click();
		}
		
	
		
	//Shipping Address
		@FindBy(id="PickUpInStore")
		private WebElement checkBoxes;
		
		@FindBy(xpath = "//div[@id='shipping-buttons-container']/..//input[@value='Continue']")
		private WebElement continuebtn2;

		public WebElement getContinuebtn2() 
		{
			return continuebtn2;
		}

		public WebElement getCheckBoxes() 
		{
			return checkBoxes;
		}
		
		public void ShippingAdd()
		{
			checkBoxes.click();
			continuebtn2.click();
		}
		
	
	//payment Method
		@FindBy(xpath = "//div[@id='payment-method-buttons-container']/..//input[@value='Continue']")
		private WebElement continuebtn3;

		public WebElement getContinuebtn3() {
			return continuebtn3;
		}

		public void paymentMethod()
		{
			continuebtn3.click();
		}

	
	//payment information
		@FindBy(xpath = "//div[@id='payment-info-buttons-container']/..//input[@value='Continue']")
		private WebElement continuebtn4;

		public WebElement getContinuebtn4() {
			return continuebtn4;
		}

		public void paymentinfo() 
		{
			continuebtn4.click();
		}
		
		
	//confirm order
		@FindBy(xpath = "//div[@id='confirm-order-buttons-container']/..//input[@value='Confirm']")
		private WebElement confirmbtn;

		public WebElement getConfirmbtn() {
			return confirmbtn;
		}

		public void confirmorder()
		{
			confirmbtn.click();
		}	
}
