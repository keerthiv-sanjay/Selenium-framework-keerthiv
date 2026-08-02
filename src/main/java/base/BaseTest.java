package base;

import org.openqa.selenium.WebDriver;

import utilities.DriverFactory;
import utilities.PropertyReader;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.apache.logging.log4j.Logger;
import utilities.Log;

public class BaseTest {

	private static final Logger logger = Log.logger(BaseTest.class);

	protected WebDriver driver;

	@BeforeMethod
	public void Setup() throws InterruptedException {

		driver = DriverFactory.getDriver();
		driver.manage().window().maximize();
		driver.get(PropertyReader.getProperty("url"));

		logger.info("URL Recieved");

	}

	@AfterMethod
	public void Teardown() throws InterruptedException {

		logger.info("Closing Browser");

		DriverFactory.quitDriver();

	}

}
