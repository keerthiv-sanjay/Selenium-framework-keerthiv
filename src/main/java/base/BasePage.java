package base;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Keys;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utilities.WaitUtility;

public class BasePage {
	protected WebDriver driver;

	private static final Logger logger = LogManager.getLogger(BasePage.class);

	public BasePage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	protected void click(WebElement element) { // Click Method

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);

	    WaitUtility.waitForVisibility(driver, element);

	    WaitUtility.waitForClickable(driver, element);

	    try {

	        element.click();

	    } catch (Exception e) {

	        System.out.println("Normal click failed. Using JavaScript click.");

	        js.executeScript("arguments[0].click();", element);

	    }
	}

	protected void sendKeys(WebElement element, String value) { // to type text
		element.clear();
		element.sendKeys(value);
	}

	protected String getText(WebElement element) { // to get text
		WaitUtility.waitForVisibility(driver, element);

		WaitUtility.waitForClickable(driver, element);
		return element.getText();
	}
	
	protected List<String> getText(List<WebElement> elements) {

	    List<String> textList = new ArrayList<>();

	    for (WebElement element : elements) {

	        WaitUtility.waitForVisibility(driver, element);
	        textList.add(element.getText());

	    }

	    return textList;
	}

	protected String getTitle() { // to get page title
		return driver.getTitle();
	}

	protected String getCurrentUrl() {
		return driver.getCurrentUrl();
	}

	protected void Refresh() {
		driver.navigate().refresh();
	}

	protected void DoubleClick(WebElement element) { // DoubleClick Method
		Actions actions = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);

		WaitUtility.waitForVisibility(driver, element);

		WaitUtility.waitForClickable(driver, element);

		try {
			actions.doubleClick(element).perform();
		} catch (Exception e) {
			System.out.println("Normal click failed. Using JavaScript click.");
			js.executeScript("arguments[0].click();", element);
		}
	}

	protected void RightClick(WebElement element) { // Click Method
		Actions actions = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);

		WaitUtility.waitForVisibility(driver, element);

		WaitUtility.waitForClickable(driver, element);

		try {
			actions.contextClick(element).perform();
		} catch (Exception e) {
			System.out.println("Normal click failed. Using JavaScript click.");
			js.executeScript("arguments[0].click();", element);
		}
	}

	// GET CURRENT WINDOW HANDLE
	protected String GetWindowHandle() {
		return driver.getWindowHandle();
	}

	// Get all window handles
	protected Set<String> getAllWindowHandles() {
		return driver.getWindowHandles();
	}

	// Switch to a specific window
	protected void switchToWindow(String windowHandle) {
		driver.switchTo().window(windowHandle);
	}

	// Switch to newly opened window
	protected void switchToNewWindow(String parentWindow) {
		for (String window : driver.getWindowHandles()) {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}
	}

	// Close current window and switch back
	protected void closeCurrentWindowAndSwitchBack(String parentWindow) {
		driver.close();
		driver.switchTo().window(parentWindow);
	}
	
	protected void clear(WebElement element) {
	    WaitUtility.waitForVisibility(driver, element);
	    element.clear();
	}
	
	protected boolean isDisplayed(WebElement element) {
	    WaitUtility.waitForVisibility(driver, element);
	    return element.isDisplayed();
	}
	protected boolean isEnabled(WebElement element) {
	    WaitUtility.waitForVisibility(driver, element);
	    return element.isEnabled();
	}
	protected boolean isSelected(WebElement element) {
	    WaitUtility.waitForVisibility(driver, element);
	    return element.isSelected();
	}
	
	protected String getAttribute(WebElement element, String attribute) {
	    WaitUtility.waitForVisibility(driver, element);
	    return element.getDomAttribute(attribute);
	}
	protected void hover(WebElement element) {

	    WaitUtility.waitForVisibility(driver, element);

	    Actions actions = new Actions(driver);
	    actions.moveToElement(element).perform();
	}
	protected void dragAndDrop(WebElement source, WebElement target) {

	    WaitUtility.waitForVisibility(driver, source);
	    WaitUtility.waitForVisibility(driver, target);

	    Actions actions = new Actions(driver);
	    actions.dragAndDrop(source, target).perform();
	}
	
	protected void scrollIntoView(WebElement element) {

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript(
	        "arguments[0].scrollIntoView({block:'center'});",
	        element);
	}
	protected void scrollBy(int x, int y) {

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript(
	        "window.scrollBy(arguments[0],arguments[1]);",
	        x,
	        y);
	}
	
	protected void scrollToTop() {

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("window.scrollTo(0,0);");
	}
	

	protected void uploadFile(WebElement element, String filePath) {

	    WaitUtility.waitForVisibility(driver, element);

	    element.sendKeys(filePath);
	}
	protected void pressEnter(WebElement element) {

	    WaitUtility.waitForVisibility(driver, element);

	    element.sendKeys(Keys.ENTER);
	}
	protected void selectDropdownByValue(WebElement element,
            String value) {

Select select = new Select(element);

select.selectByValue(value);
}
	protected void selectDropdownByIndex(WebElement element,
            int index) {

Select select = new Select(element);

select.selectByIndex(index);
}
	

}
