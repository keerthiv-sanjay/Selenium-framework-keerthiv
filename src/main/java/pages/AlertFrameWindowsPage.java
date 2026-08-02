package pages;

import java.util.List;
import java.util.Set;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;
import utilities.AlertUtility;
import utilities.Log;
import utilities.WaitUtility;

public class AlertFrameWindowsPage extends BasePage{
	
	public AlertFrameWindowsPage(WebDriver driver) {
		super(driver);
	}
	
	
	@FindBy(xpath = "//span[text()='Browser Windows']")
	private WebElement BrowserWindowSection;
	
	@FindBy(xpath = "//button[text()='New Tab']")
	private WebElement newTab;
	
	@FindBy(xpath = "//button[text()='New Window']")
	private WebElement newWindow;
	
	@FindBy(xpath = "//button[text()='New Window Message']")
	private WebElement newwindowMessage;
	
	@FindBy(xpath = "//span[text()='Alerts']")
	private WebElement alertsSection;
	
	@FindBy(xpath = "//span[text()='Nested Frames']")
	private WebElement nestedFrameSection;
	
	@FindBy(xpath = "//span[text()='Modal Dialogs']")
	private WebElement modalDialogBoxSection;
	
	@FindBy(xpath = "//button[@id='alertButton' and text()='Click me'][1]")
	private WebElement alertClickMe;
	
	@FindBy(xpath = "//span[@id='confirmResult']")
	private WebElement cnfrmCLickText;
	
	@FindBy(xpath = "//button[@id='confirmButton' and text()='Click me'][1]")
	private WebElement cnfrmClickME;
	
	@FindBy(xpath = "//button[@id='promtButton' and text()='Click me'][1]")
	private WebElement promptClickMe;
	
	@FindBy(xpath = "//span[@id='promptResult']")
	private WebElement promptResult;
	
	@FindBy(xpath = "//button[@id='showSmallModal' and text()='Small modal']")
	private WebElement smallModelButton;
	
	@FindBy(xpath = "//button[@id='showLargeModal' and text()='Large modal']")
	private WebElement largeModelButton;
	
	@FindBy(xpath = "//button[@id='closeSmallModal' and text()='Close']")
	private WebElement closeSmallModel;
	
	@FindBy(xpath = "//button[@id='closeLargeModal' and text()='Close']")
	private WebElement closeLargeModel;
	
	@FindBy(xpath = "//div[@class='modal-body']")
	private WebElement smallModelPopUp;
	
	@FindBy(xpath = "//div[@class='modal-body']")
	private WebElement largeModelHeading;
	
	public void OpenBrowserWindowSection() {
		click(BrowserWindowSection);
	}
	
	@FindBy(xpath="//iframe[@id='frame1']")
	private WebElement parentFrame;

	@FindBy(xpath="//iframe")
	private WebElement childFrame;

	@FindBy(tagName="body")
	private WebElement frameText;
	
	public String newTabValidation() {
		String parent = driver.getWindowHandle();

	    click(newTab);

	    Set<String> windows = driver.getWindowHandles();

	    for (String window : windows) {

	        if (!window.equals(parent)) {

	            driver.switchTo().window(window);
	            break;
	        }
	    }

	    System.out.println("New Tab Title : " + driver.getTitle());

	    closeCurrentWindowAndSwitchBack(parent);

	    System.out.println("Parent Title : " + driver.getTitle());
	    
	    return getTitle();
	}
	
	public String newWindowValidation() {
		String originalWindow1 = driver.getWindowHandle();
		click(newWindow);
		
		 Set<String> windows = driver.getWindowHandles();

		    for (String window : windows) {

		        if (!window.equals(originalWindow1)) {

		            driver.switchTo().window(window);
		            break;
		        }
		    }
		
 String newTabTitle = driver.getTitle();
		 
		 System.out.println("Information from new tab: " + newTabTitle);

 //Return back to the original tab using its handle
		 closeCurrentWindowAndSwitchBack(originalWindow1);

 //Verify you are back on the original page
         System.out.println("Returned back to: " + driver.getTitle());
         
         return getTitle();
	}
	
	public String newWindowMessageValidation() {
		String mainWindow = driver.getWindowHandle();

	    click(newwindowMessage);

	    System.out.println("Window Count : " + driver.getWindowHandles().size());

	    for (String window : driver.getWindowHandles()) {

	        System.out.println("Handle : " + window);

	        if (!window.equals(mainWindow)) {

	            driver.switchTo().window(window);

	            break;
	        }
	    }

	    System.out.println("Current Handle : " + driver.getWindowHandle());

	    System.out.println("Current Title : " + driver.getTitle());

	    System.out.println("Current URL : " + driver.getCurrentUrl());

	    return "";
	}
	
	public void OpenAlertsSection() {
		click(alertsSection);
	}
	
	public String SeeAlertClick() {
		click(alertClickMe);
		String text = AlertUtility.getAlert(driver).getText();
		AlertUtility.acceptAlert(driver);
		return text ;
	}
	
	public String ConfirmAlertClick() {
		click(cnfrmClickME);
		String text1 = AlertUtility.getAlertText(driver);
		AlertUtility.acceptAlert(driver);
		return text1 ;
		
	}
	
	public String confirmAlertText() {
	    return getText(cnfrmCLickText);
	}
	public String PromptAlertClick(String kname) {
		click(promptClickMe);
		AlertUtility.sendTextToAlert(driver,kname);
		AlertUtility.acceptAlert(driver);
		return getText(promptResult);
	}
	
	public void OpenModalDialogPage() {
		click(modalDialogBoxSection);
	}
	
	public void ClickSmallModelButton() {
		click(smallModelButton);
	}
	
	public String SmallModelValidation() {
		String text4 =getText(smallModelPopUp);
		click(closeSmallModel);
		return text4;
	}
	
	public void ClickLargeModelButton() {
		click(largeModelButton);
	}
	public String LargeModelValidation() {
		String text5 =getText(largeModelHeading);
		click(closeLargeModel);
		return text5;
	}
	
	public void OpenNestedFramesPage() {
		click(nestedFrameSection);
	}
	
	public String ParentFrameNavigation() {
		driver.switchTo().frame(parentFrame);

	    String parent = getText(frameText);
	    System.out.println("parent frame is  "+ parent);
	    return parent;
	}
	
	public String ChildFrameNavigation() {
		driver.switchTo().frame(childFrame);
		
	    String child = getText(frameText);
	    System.out.println("child frame is  "+ child);
	    return child;
	}
	
	public String nestedFrameValidation() {
           driver.switchTo().defaultContent();
           String title = getTitle();
           return title ;
	}
}