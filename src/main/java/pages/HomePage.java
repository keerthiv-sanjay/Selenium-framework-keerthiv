package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class HomePage extends BasePage{
	
	
	public HomePage (WebDriver driver) { 
		
	    super(driver);
	}
	
	@FindBy(xpath="//img[@alt='Selenium Online Training']")
	public WebElement pagetitle;
	
	@FindBy(xpath="//h5[text()='Elements']")
	public WebElement ElementsSection;           //h5[text()='Elements']
	
	@FindBy(xpath="//h5[text()='Forms']")
	public WebElement FormsSection;
	
	@FindBy(xpath="//h5[text()='Alerts, Frame & Windows']")
	public WebElement AlertFrameSection;
	
	@FindBy(xpath="//h5[text()='Widgets']")
	public WebElement WidgetsSection;
	
	@FindBy(xpath="//h5[text()='Interactions']")
	public WebElement InteractionsSection;
	
	@FindBy(xpath="//h5[text()='Book Store Application']")
	public WebElement BookStoreSection;

	
	public String Title () {
		String title = driver.getTitle();
		click(pagetitle);
		return title ;
	}
	
	public String ElementsSectionBox() { 
		String ElementsSectionT = ElementsSection.getText();
		return ElementsSectionT ;
	}

	public String FormsSectionBox() { 
		String FormsSectionBoxT =FormsSection.getText();
		return FormsSectionBoxT ;
	}

	public String AlertFrameSectionBox() { 
		String AlertFrameSectionT = AlertFrameSection.getText();
		return AlertFrameSectionT ;
	}

	public String WidgetsSectionBox() { 
		String WidgetsSectionT = WidgetsSection.getText();
		return WidgetsSectionT ;
	}

	public String InteractionsSectionBox() { 
		String InteractionsSectionT = InteractionsSection.getText();
		return InteractionsSectionT ;
	}

	public String BookStoreSectionBox() { 
		String BookStoreSectionT = BookStoreSection.getText();
		return BookStoreSectionT ;
	}

	public void ElementsSectionClick() {
		click(ElementsSection);
	}
	
	public void FormsSectionClick() {
		click(FormsSection);
	}
	
	public void AlertFrameWindowsClick() {
		click(AlertFrameSection);
	}
	


}
