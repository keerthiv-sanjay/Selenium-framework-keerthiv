package utilities;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import base.BaseTest;

public class DriverFactory {

	// One WebDriver per thread
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	//this is for logging
	private static final Logger logger = Log.logger(DriverFactory.class);
	
	public static WebDriver getExistingDriver() {
	    return driver.get();
	}
	

	// Returns current thread's driver
	public static WebDriver getDriver() {

		if (driver.get() == null) {

			String browser = PropertyReader.getProperty("browser");
			
			logger.info("Browser = " + browser);

			switch (browser.toLowerCase()) {

			case "chrome":
				
				driver.set(new ChromeDriver());

				break;

			case "edge":

				driver.set(new EdgeDriver());

				break;

			case "firefox":

				driver.set(new FirefoxDriver());

				break;

			default:

				throw new RuntimeException("Invalid Browser");
			}
		}
		return driver.get();

	}

	// // Close current thread's browser
	public static void quitDriver() {

        if (driver.get()!= null) {

        	driver.get().quit();
        	// Remove driver from ThreadLocal
            driver.remove();

        }

}
}
