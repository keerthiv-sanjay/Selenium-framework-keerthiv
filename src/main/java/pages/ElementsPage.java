package pages;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ElementsPage extends BasePage {

	public ElementsPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//*[text()='Elements']")
	public WebElement elementMainTab;

	@FindBy(xpath = "//span[@class='text' and text()='Text Box']")
	public WebElement TextBox;

	@FindBy(xpath = "//h1[@class='text-center' and text()='Text Box']")
	public WebElement TextBoxHeading;

	@FindBy(xpath = "//input[@placeholder='Full Name']")
	public WebElement FullName;
	@FindBy(xpath = "//input[@placeholder='name@example.com']")
	public WebElement Email;
	@FindBy(xpath = "//textarea[@placeholder='Current Address']")
	public WebElement CurrentAddress;
	@FindBy(xpath = "/html/body/div/div/div/div/div[2]/div[1]/form/div[4]/div[2]/textarea")
	public WebElement PermanentAddress;
	@FindBy(xpath = "//*[@id=\"submit\"]")
	public WebElement SubmitButton;

	@FindBy(id = "name")
	public WebElement TextBoxResultName;

	@FindBy(id = "email")
	public WebElement TextBoxResultEmail;

	@FindBy(xpath = "//p[@id='currentAddress']")
	public WebElement TextBoxResultCurrentAddress;

	@FindBy(xpath = "//p[@id='permanentAddress']")
	public WebElement TextBoxResultPermanentAddress;

	@FindBy(xpath = "//span[@class='text' and text()='Check Box']") /////////////////// check box
	public WebElement CheckBox;

	@FindBy(xpath = "//h1[text()='Check Box']")
	public WebElement CheckBoxHeading;

	@FindBy(xpath = "//*[@id=\"root\"]/div/div/div/div[2]/div[1]/div/div[3]/div/div/div/div[1]/span[2]")
	public WebElement HomeCheckBoxExpand;
	@FindBy(xpath = "//*[@id=\"root\"]/div/div/div/div[2]/div[1]/div[1]/div[3]/div/div/div/div[6]/span[2]")
	public WebElement WorkSpaceCheckBoxExpand;

	@FindBy(xpath = "//*[@id=\"root\"]/div/div/div/div[2]/div[1]/div/div[3]/div/div/div/div[2]/span[2]")
	public WebElement DesktopCheckBoxExpand;
	@FindBy(xpath = "//*[@id=\"root\"]/div/div/div/div[2]/div[1]/div/div[3]/div/div/div/div[5]/span[2]")
	public WebElement DocumentsCheckBoxExpand;
	@FindBy(xpath = "//*[@id=\"root\"]/div/div/div/div[2]/div[1]/div/div[3]/div/div/div/div[11]/span[2]")
	public WebElement DownloadsCheckBoxExpand;

	@FindBy(xpath = "//span[@role='checkbox' and @aria-label='Select Home']")
	public WebElement HomeCheckBox;
	@FindBy(xpath = "//span[@role='checkbox' and @aria-label='Select Notes']")
	public WebElement NotesCheckBox;
	@FindBy(xpath = "//span[@role='checkbox' and @aria-label='Select React']")
	public WebElement ReactCheckBox;
	@FindBy(xpath = "//span[@role='checkbox' and @aria-label='Select Angular']")
	public WebElement AngularCheckBox;
	@FindBy(xpath = "//span[@role='checkbox' and @aria-label='Select Office']")
	public WebElement OfficeCheckBox;
	@FindBy(xpath = "//span[@role='checkbox' and @aria-label='Select Word File.doc']")
	public WebElement WordFileCheckBox;

	@FindBy(xpath = "//span[@class='text-success']")
	private List<String> menuItems;

	@FindBy(xpath = "//span[@class='text' and text()='Radio Button']") ////// Radio Button
	public WebElement RadioButton;

	@FindBy(xpath = "//h1[text()='Radio Button']")
	public WebElement RadioButtonHeading;

	@FindBy(xpath = "//input[@id='yesRadio']")
	public WebElement YesRadioButton;

	@FindBy(xpath = "//input[@id='impressiveRadio']")
	public WebElement ImpressiveRadioButton;

	@FindBy(xpath = "//span[@class='text-success' and text()='Impressive']")
	public WebElement Impressive;

	@FindBy(xpath = "//span[@class='text-success' and text()='Yes']")
	public WebElement Yes;

	@FindBy(xpath = "//span[@class='text' and text()='Buttons']") //////// Buttons
	public WebElement Buttons;

	@FindBy(xpath = "//button[@type='button' and text()='Double Click Me']")
	public WebElement DoubleClickMe;

	@FindBy(xpath = "//button[@type='button' and text()='Right Click Me']")
	public WebElement RightClickMe;

	@FindBy(xpath = "//button[@type='button' and text()='Click Me']")
	public WebElement ClickME;

	@FindBy(xpath = "//p[@id='doubleClickMessage' and text()='You have done a double click']")
	public WebElement DoubleClickMessage;

	@FindBy(xpath = "//p[@id='rightClickMessage' and text()='You have done a right click']")
	public WebElement RightClickMessage;

	@FindBy(xpath = "//p[@id='dynamicClickMessage' and text()='You have done a dynamic click']")
	public WebElement ClickMessage;

	@FindBy(xpath = "//span[@class='text' and text()='Web Tables']") //// WebTables
	public WebElement WebTables;

	@FindBy(xpath = "//h1[text()='Web Tables']")
	public WebElement WebTablesHeading;

	@FindBy(xpath = "//button[@type='button' and text()='Add']")
	public WebElement WebTablesAddButton;

	@FindBy(xpath = "//input[@placeholder='First Name']")
	public WebElement WebtablesFirstName;

	@FindBy(xpath = "//input[@placeholder='Last Name']")
	public WebElement WebtablesLastName;

	@FindBy(xpath = "//input[@placeholder='name@example.com']")
	public WebElement WebtablesEmail;

	@FindBy(xpath = "//input[@placeholder='Age']")
	public WebElement WebtablesAge;

	@FindBy(xpath = "//input[@placeholder='Salary']")
	public WebElement WebtablesSalary;

	@FindBy(xpath = "//input[@placeholder='Department']")
	public WebElement WebtablesDepartment;

	@FindBy(xpath = "//button[@type='submit' and text()='Submit']")
	public WebElement WebtablesSubmitButton;

	@FindBy(xpath = "//span[@id='edit-record-4']")
	public WebElement WebtablesEditButton;

	@FindBy(xpath = "//span[@id='delete-record-4']")
	public WebElement WebtablesDeleteButton;

	@FindBy(xpath = "//input[@id='searchBox']")
	public WebElement WebtablesSearchBox;

	@FindBy(xpath = "//tr[4]/td")
	public List<WebElement> Webtables4thRecord;

	@FindBy(xpath = "//span[@class='text' and text()='Links']")      ///linksss
	public WebElement Links;
	
	@FindBy(xpath = "//h1[text()='Links']")
	public WebElement LinksHeading;
	
	@FindBy(xpath = "//a[@id='simpleLink' and text()='Home']")
	public WebElement HomeLink;
	
	@FindBy(xpath = "//a[@id='dynamicLink' ]")
	public WebElement DynamicLink;
	
	@FindBy(xpath = "//span[@class='text' and text()='Broken Links - Images']")
	public WebElement TyDOOLink;

	@FindBy(xpath = "//span[@class='text' and text()='Dynamic Properties']")
	public WebElement DynamicProperties;

	public void TextBoxNavigation() {
		click(TextBox);
	}

	public String TextBoxHeadingString() {

		return getText(TextBoxHeading);
	}

	public List<String> TextBoxValidation(String Fullname, String email, String permAddress, String CurAddress)
			throws InterruptedException {

		click(TextBox);

		FullName.sendKeys(Fullname);
		Email.sendKeys(email);
		CurrentAddress.sendKeys(CurAddress);
		PermanentAddress.sendKeys(permAddress);

		click(SubmitButton);

		Thread.sleep(3000);


		return Arrays.asList(TextBoxResultName.getText(), TextBoxResultEmail.getText(),
				TextBoxResultCurrentAddress.getText(), TextBoxResultPermanentAddress.getText());

	}

	public void CheckBoxNavigation() {
		click(CheckBox);
	}

	public void CheckBoxValidation() {
		click(CheckBox);
		click(HomeCheckBoxExpand);
		click(DesktopCheckBoxExpand);
		click(NotesCheckBox);
		click(DocumentsCheckBoxExpand);
		click(WorkSpaceCheckBoxExpand);
		click(ReactCheckBox);
		click(AngularCheckBox);

		click(OfficeCheckBox);
		click(DownloadsCheckBoxExpand);
		click(WordFileCheckBox);

	}

	public List<String> CheckBoxValidationResults() {
		return menuItems;
	}

	public String RadioButtonNavigation() {
		click(RadioButton);
		return RadioButtonHeading.getText();
	}

	public boolean YesRadioButtonValidation() {
		click(YesRadioButton);
		return YesRadioButton.isEnabled();
	}

	public String YesRadioButtonText() {
		return Yes.getText();
	}

	public boolean ImpressiveRadioButtonValidation() {
		click(ImpressiveRadioButton);
		return ImpressiveRadioButton.isEnabled();
	}

	public String ImpressiveRadioButtonText() {
		return Impressive.getText();
	}

	public void ButtonBoxNavigation() {
		click(Buttons);
	}

	public List<String> ButtonBoxValidation() {
		click(ClickME);
		DoubleClick(DoubleClickMe);
		RightClick(RightClickMe);

		return Arrays.asList(DoubleClickMessage.getText(), RightClickMessage.getText(), ClickMessage.getText());
	}

	public void WebTablesNavigation() {
		click(WebTables);
	}

	public String WebTablesHeadingValidation() {
		return WebTablesHeading.getText();
	}

	public List<WebElement> WebTablesValidation(String FirstName, String LastName, String Email, String Department,
			String string, String string2) {
		click(WebTablesAddButton);
		sendKeys(WebtablesFirstName,FirstName);
		sendKeys(WebtablesLastName,LastName);
		sendKeys(WebtablesEmail,Email);
		sendKeys(WebtablesAge,String.valueOf(string));
		sendKeys(WebtablesSalary,String.valueOf(string2));
		sendKeys(WebtablesDepartment,Department);
		click(WebtablesSubmitButton);

		return Webtables4thRecord;
	}

	public List<WebElement> WebTablesEditValidation(String FirstName, String LastName, String Email, String Department,
			String age, String salary) {
		click(WebtablesEditButton);
		sendKeys(WebtablesFirstName,FirstName);
		sendKeys(WebtablesLastName,LastName);
		sendKeys(WebtablesEmail,Email);
		sendKeys(WebtablesAge,age);
		sendKeys(WebtablesSalary,salary);
		sendKeys(WebtablesDepartment,Department);
		click(WebtablesSubmitButton);

		return Webtables4thRecord;
	}
	
	public void LinksNavigation() {
		click(Links);
	}

	public String LinksHeadingValidation() {
		return LinksHeading.getText();
	}
	
	public String LinksValidation() {
		String currentHandle = GetWindowHandle();
		click(HomeLink);
		return currentHandle;
	}
	
	public Void MainWindowSwitchBack (String Window) {
		closeCurrentWindowAndSwitchBack(Window);
		return null;
	}
	
	public String DynamicLinkValidation() {
		String currentHandle = GetWindowHandle();
		click(DynamicLink);
		return currentHandle;
		
	}


}
