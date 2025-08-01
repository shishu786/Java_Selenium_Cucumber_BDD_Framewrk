package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OffersPage {

	public WebDriver driver;

	// Constructor to invoke/ Initialize WebDriver Object

	public OffersPage(WebDriver driver) {
		this.driver = driver;
	}

	// locators
	By search = By.xpath("//*[@id='search-field']");
	By productName = By.cssSelector("tr td:nth-child(1)");

	public void searchItem(String name)

	{
		driver.findElement(search).sendKeys(name);
	}

	public void getSearchText() {

	}

	public String getProductName() {
		return driver.findElement(productName).getText();
	}

}