package hooks;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import utilities.DriverFactory;
import utilities.PropertyReader;
import utilities.ScreenshotUtility;
import io.cucumber.java.Scenario; //You can access the currently running scenario.

public class Hooks {

	@Before(order = 1)
	public void setUpOrder1() {

		// this block will execute first in before order

		// same is applicable for After

	}

	@Before(order = 2)
	public void setUp() {

		DriverFactory.getDriver().get(PropertyReader.getProperty("url"));

	}

	@BeforeStep // These execute before and after every single step.
	public void beforeStep(Scenario scenario) { //// You can access the currently running scenario.

		System.out.println("Starting Step " + scenario.getName());

	}

	@AfterStep // These execute before and after every single step.
	public void afterStep(Scenario scenario) { //// You can access the currently running scenario.

		System.out.println("Completed Step " + scenario.getName());

	}

	@After(order = 2)
	public void takeScreenshotOnFailure(Scenario scenario) {

	    System.out.println("Inside @After Hook");

	    if (scenario.isFailed()) {

	        System.out.println("Scenario Failed");

	        WebDriver driver = DriverFactory.getExistingDriver();

	        System.out.println("Driver = " + driver);

	        if (driver == null) {
	            System.out.println("Driver is NULL");
	            return;
	        }

	        System.out.println("Title = " + driver.getTitle());
	        System.out.println("URL = " + driver.getCurrentUrl());

	        ScreenshotUtility.captureScreenshot(driver, scenario.getName());

	        byte[] screenshot = ScreenshotUtility.captureScreenshotBytes(driver);

	        System.out.println("Screenshot Size = " + screenshot.length);

	        scenario.attach(screenshot, "image/png", scenario.getName());

	        System.out.println("Screenshot Attached");
	    }
	}

	@After(order = 1)
	public void tearDown() throws InterruptedException {

		DriverFactory.quitDriver();

	}

}