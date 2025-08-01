package stepDefinitions;


import org.testng.Assert;
import io.cucumber.java.en.Then;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import utils.TestContextSetup;

public class offerPageStepDefinition {

	TestContextSetup testContextSetup;
	public String offerPageProductName; // Declare offerPageProductName to store product name in the offers page.
	// public String landingPageProductName; // This will hold the product name from
	// LandingPageStepDefinition for comparison.

	// Constructor injection of TestContextSetup
	public offerPageStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
	}

	@Then("^user searched for (.+) shortname in offers page")
	public void user_searched_for_same_shortname_in_offers_page(String shortName) throws InterruptedException {
		// Use the shared driver from TestContextSetup

		switchToOffersPage();
		//OffersPage offerPage = new OffersPage(testContextSetup.driver);
		OffersPage offerPage = testContextSetup.pageObjectManager.OffersPage();
		offerPage.searchItem(shortName);
		Thread.sleep(2000);

		// Extract the product name from the offers page
		offerPageProductName = offerPage.getProductName();
	}

	public void switchToOffersPage() {
		
		LandingPage landingPage= testContextSetup.pageObjectManager.getLandingPage();
		landingPage.selectTopDealsPage();
		testContextSetup.genericUtils.switchWindowToChild();


	}

	@Then("validate product name in offers page matches with Landing Page")
	public void validate_product_name_in_offers_page_matches_with_landing_page() {
		// Compare the product names between Landing Page and Offers Page
		Assert.assertEquals(offerPageProductName, testContextSetup.landingPageProductName);
	}
}
