package utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {

	private static final int TIMEOUT = 10;

	/**
	 * Returns WebDriverWait object
	 */

	private static WebDriverWait getWait(WebDriver driver) {

		return new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));

	}

	/**
	 * Wait until element is visible
	 */
	public static WebElement waitForVisibility(WebDriver driver, WebElement element) {

		return getWait(driver).until(ExpectedConditions.visibilityOf(element));

	}

	/**
	 * Wait until element is clickable
	 */
	public static WebElement waitForClickable(WebDriver driver, WebElement element) {

		return getWait(driver).until(ExpectedConditions.elementToBeClickable(element));

	}

	/**
	 * Wait until element disappears
	 */
	public static boolean waitForInvisibility(WebDriver driver, WebElement element) {

		return getWait(driver).until(ExpectedConditions.invisibilityOf(element));

	}
	
	/**
	 * Wait until element becomes selected
	 */
	public static boolean waitForSelection(WebDriver driver,
	                                       WebElement element) {

	    return getWait(driver)
	            .until(ExpectedConditions.elementToBeSelected(element));

	}

	/**
	 * Wait until locator is present in DOM
	 */
	public static WebElement waitForPresence(WebDriver driver, By locator) {

		return getWait(driver).until(ExpectedConditions.presenceOfElementLocated(locator));

	}

	/**
	 * Wait until locator is visible
	 */
	public static WebElement waitForVisibility(WebDriver driver, By locator) {

		return getWait(driver).until(ExpectedConditions.visibilityOfElementLocated(locator));

	}

	/**
	 * Wait until text appears inside element
	 */
	public static boolean waitForText(WebDriver driver, WebElement element, String text) {

		return getWait(driver).until(ExpectedConditions.textToBePresentInElement(element, text));

	}

	/**
	 * Wait until page title becomes expected title
	 */
	public static boolean waitForTitle(WebDriver driver, String title) {

		return getWait(driver).until(ExpectedConditions.titleIs(title));

	}

	/**
	 * Wait until URL contains text
	 */
	public static boolean waitForUrlContains(WebDriver driver, String url) {

		return getWait(driver).until(ExpectedConditions.urlContains(url));

	}

}
