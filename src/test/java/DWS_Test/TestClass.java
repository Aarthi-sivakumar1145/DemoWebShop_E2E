package DWS_Test;


import org.testng.annotations.Test;
import BasePack.BaseClass;
import DWS_GeneralUtility.checkoutDetails_ExcelUtility;
import DWS_GeneralUtility.javaUtility;
import DWS_Pom.cartpage;
import DWS_Pom.checkout;
import DWS_Pom.productPage;

public class TestClass extends BaseClass  
{
	
	@Test
	public void add1prod() throws Throwable{
		
		productPage pp = new productPage(driver);
		pp.add1ProdtoCart();
		
		cartpage cp = new cartpage(driver);
		cp.checkoutClick();
		
		
		//Reading the data from excel utility
		checkoutDetails_ExcelUtility coeutil = new checkoutDetails_ExcelUtility();
		String country = coeutil.ReadDataFromCartOutDetailsExcelFile("Checkout", 1, 0);
		String city = coeutil.ReadDataFromCartOutDetailsExcelFile("Checkout", 1, 1);
		String add1 = coeutil.ReadDataFromCartOutDetailsExcelFile("Checkout", 1, 2);
		String add2 = coeutil.ReadDataFromCartOutDetailsExcelFile("Checkout", 1, 3);
		String zip = coeutil.ReadDataFromCartOutDetailsExcelFile("Checkout", 1, 4);
		
		
		//Reading the data from java utility
		javaUtility jutil = new javaUtility();
		String randomPhone = String.valueOf(jutil.getTenDigitRandomNo());
		
		checkout co = new checkout(driver);		
		co.selectCountry(country);
		co.BillingAdd(city, add1, add2, zip, randomPhone);
		co.ShippingAdd();
		co.paymentMethod();
		co.paymentinfo();
		co.confirmorder();
		Thread.sleep(2000);
	}
	
	
	
	
	
	@Test
	public void add2prod() throws Throwable{
		
		productPage pp = new productPage(driver);
		pp.add2ProdtoCart();
		
		cartpage cp = new cartpage(driver);
		cp.checkoutClick();

		checkout co = new checkout(driver);		
		co.selectCountry("India");
		co.BillingAdd("chennai","Anna Nagar","Jawaharlal Nehru main Road","600040","9876543210");
		
		co.ShippingAdd();
		co.paymentMethod();
		co.paymentinfo();
		co.confirmorder();
		Thread.sleep(2000);
	}
}
