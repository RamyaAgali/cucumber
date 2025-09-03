package stepdefinitions;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;

import com.utils.TestContextSetup;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

public class Hooks {
	
	TestContextSetup testContextSetup;
	public Hooks(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
	}
	@After
	public void AfterScenario() throws IOException {
		testContextSetup.testBase.WebDriver().quit();
	}
	@AfterStep
	public void AddScreenShot(Scenario scenario) throws WebDriverException, IOException {
		if(scenario.isFailed()) {
			File sourcePath = ((TakesScreenshot)testContextSetup.testBase.WebDriver()).getScreenshotAs(OutputType.FILE);
			byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
			scenario.attach(fileContent, "image/png", "image");
		}
		
	}
}
