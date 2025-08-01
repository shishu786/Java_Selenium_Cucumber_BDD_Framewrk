package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.LandingPage;
import utils.TestContextSetup;

public class LandingPageStepDefinition {

    WebDriver driver;
    public String landingPageProductName;
    public String offerPageProductName;
    TestContextSetup testContextSetup;
    LandingPage landingPage;
    

    // Constructor where we initialize the WebDriver
    public LandingPageStepDefinition(TestContextSetup testContextSetup) {
        this.testContextSetup = testContextSetup;
      this.landingPage =  testContextSetup.pageObjectManager.getLandingPage();
        // Initialize WebDriver here
      
        
    }

    @Given("User is on GreenCart Landing page")
    public void user_is_on_green_cart_landing_page() {
		/*
		 * WebDriverManager.chromedriver().setup(); testContextSetup.driver = new
		 * ChromeDriver(); // Initializing WebDriver testContextSetup.driver.get(
		 * "https://rahulshettyacademy.com/seleniumPractise/#/");
		 * testContextSetup.driver.manage().window().maximize();
		 */
    	Assert.assertTrue(landingPage.getTitleLandingPage().contains("GreenKart"));
    }

    @When("^user searched with Shortname (.+) and extracted actual name of product$")
    public void user_searched_with_shortname_tom_and_extracted_actual_name_of_product(String shortName) throws InterruptedException {
       
    	
        landingPage.searchItem(shortName);
        Thread.sleep(2000);
        
        testContextSetup.landingPageProductName = landingPage.getProductName().split("-")[0].trim();
        System.out.println(landingPageProductName + " i extracted from the HOMEPAGE....");
    }
    
    @When("Added {string} items of the selected product to cart")
    public void Added_item_product(String quantity)
    {
    	landingPage.incrementQuantity(Integer.parseInt(quantity));
    	landingPage.addToCart();
    }

    
}
