package DWS_Pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	 WebDriver driver;
	
	public RegisterPage (WebDriver driver)
	{
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[@href='/register']")
	private WebElement register;
	
	@FindBy(id="gender-female")
	private WebElement femaleradioBtn;
	
	@FindBy(id="gender-male")
	private WebElement maleradioBtn;
	
	@FindBy(id="FirstName")
	private WebElement frstname;
	
	@FindBy(id="LastName")
	private WebElement lastname;
	
	@FindBy(id="Email")
	private WebElement email;
	
	@FindBy(id="Password")
	private WebElement pwd;
	
	@FindBy(id="ConfirmPassword")
	private WebElement confirmpwd;

	public WebElement getRegister() {
		return register;
	}

	public WebElement getfemaleGender() {
		return femaleradioBtn;
	}
	
	public WebElement getmaleGender() {
		return maleradioBtn;
	}
	

	public WebElement getFrstname() {
		return frstname;
	}


	public WebElement getLastname() {
		return lastname;
	}


	public WebElement getEmail() {
		return email;
	}


	public WebElement getPwd() {
		return pwd;
	}


	public WebElement getConfirmpwd() {
		return confirmpwd;
	}
	
	@FindBy(linkText = "New products")
	private WebElement productpage;

	
	//method declaration statement
	public void personalDetailsForFemale(String firstname1, String lastname, String email, String password , String cfmpasssword )
	{
		//getRegister().click();
		getfemaleGender().click();
		getFrstname().sendKeys(firstname1);
		getLastname().sendKeys(lastname);
		getEmail().sendKeys(email);
	    getPwd().sendKeys(password);
		getConfirmpwd().sendKeys(cfmpasssword);	
		
		 driver.findElement(By.id("register-button")).click();
		productpage.click();
	}
	
	public void personalDetailsForMale(String firstname1, String lastname, String email, String password , String cfmpasssword )
	{
		getRegister().click();
		getmaleGender().click();
		getFrstname().sendKeys(firstname1);
		getLastname().sendKeys(lastname);
		getEmail().sendKeys(email);
		getPwd().sendKeys(password);
		getConfirmpwd().sendKeys(cfmpasssword);
		productpage.click();

	}

}