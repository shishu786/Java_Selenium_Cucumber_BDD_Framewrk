 package stepDefinitions;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import utils.TestContextSetup;

public class Hooks {
	TestContextSetup testCoutextSetup;
	
	public Hooks (TestContextSetup testContextSetup)
	{
		this.testCoutextSetup = testContextSetup;
	}
	
	@After
	public void AfterScenario() throws IOException
	{
		testCoutextSetup.testBase.WebDriverManager().quit();
		
	} 
	
	@AfterStep
	public void AddScreenshot(Scenario scenario) throws IOException
	{
		WebDriver driver =testCoutextSetup.testBase.WebDriverManager();
		if(scenario.isFailed())
		{
		//screenshot
		File sourcePath=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
		// here in above step we are converting the file In the byte format because
		//below attach() method accept thr data in the form of byte
		scenario.attach(fileContent, "image/png", "image"); // to attach SS in extent report 
		
		
		}
		
	}

}
