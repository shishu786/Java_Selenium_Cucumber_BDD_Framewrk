 package PageObjectManager;

import org.openqa.selenium.WebDriver;

import pageObjects.CheckoutPage;
import pageObjects.LandingPage;
import pageObjects.OffersPage;

public class PageObjectManager {
	
	public LandingPage landingPage;
	public OffersPage offersPage;
	public WebDriver driver;
	public CheckoutPage checkoutPage;
	
	public PageObjectManager(WebDriver driver)
	{
		this.driver = driver;
	}
	
	

	public LandingPage getLandingPage()  //  return Type is class name return type
	{
		landingPage = new LandingPage(driver);
		return landingPage;  
	}
	
	public OffersPage OffersPage()  //  return Type is class name return type
	{
		offersPage = new OffersPage(driver);
		return offersPage;
	} 

public CheckoutPage getCheckoutPage()
{
	checkoutPage = new CheckoutPage(driver);
	return checkoutPage;
}
}
