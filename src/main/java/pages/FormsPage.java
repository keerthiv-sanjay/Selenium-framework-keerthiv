package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class FormsPage extends BasePage {
	
	public FormsPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//span[text()='Practice Form']")
	private WebElement PracticeFormSection;

	@FindBy(xpath = "//h1[@class='text-center' and text()='Practice Form']")
	private WebElement FormsPageTitle;
	
	@FindBy(xpath = "//input[@placeholder='First Name']")
	private WebElement FirstName;
	
	@FindBy(xpath = "//input[@placeholder='Last Name']")
	private WebElement LastName;
	
	@FindBy(xpath = "//input[@placeholder='name@example.com']")
	private WebElement Email;
	
	@FindBy(xpath = "//input[@type='radio' and @value='Male']")
	private WebElement MaleCheckbox;
	
	@FindBy(xpath = "//input[@placeholder='Mobile Number']")
	private WebElement MobileNumberField;
	
	@FindBy(xpath = "//input[@id='dateOfBirthInput']")
	private WebElement DOB;
	
	@FindBy(xpath = "//div[@class='subjects-auto-complete__input-container css-19bb58m']")
	private WebElement Subjects;

	@FindBy(xpath = "//input[@id='hobbies-checkbox-1' and @value='1']")
	private WebElement HobbiesSportsCheckbox;

	@FindBy(xpath = "//textarea[@placeholder='Current Address']")
	private WebElement CurrentAddress;

	@FindBy(xpath = "//*[@id='state']/div")
	private WebElement StateDropDown;

	@FindBy(xpath = "//*[@id='city']/div/div[1]/div[2]")
	private WebElement CityDropdown;

	@FindBy(xpath = "//button[@id='submit']")
	private WebElement SubmitButton;

	@FindBy(xpath = "//div[@class='modal-title h4']")
	private WebElement submissionHeading;

	@FindBy(xpath = "//div[@class='modal-body']")
	public List<WebElement> submisison_details;

	@FindBy(xpath = "//button[text()='Close']")
	private WebElement CloseButton;
	
	@FindBy(xpath="//table[@class='table table-dark table-striped table-bordered table-hover']//tbody/tr")
	private List<WebElement> submissionDetails;
	
	public void PracticeFormSectionClick() {
		click(PracticeFormSection);
	}
	
	
	public void FirstNameEnter(String firstname) {
		sendKeys(FirstName,firstname);
	}
	
	public void LastNameEnter(String lastname) {
		sendKeys(LastName,lastname);
	}
	
	public void EmailTextEnter(String email) {
		sendKeys(Email,email);
	}
	
	public void SelectMaleCheckbox() {
		click(MaleCheckbox);
	}
	
	public void MobileNumText(String mobno) {
		sendKeys(MobileNumberField,mobno);
	}
	
	public void DateOBText(String dobT) {
		sendKeys(DOB,dobT);
	}
	
	public void SubjectsText(String subjectt) {
		sendKeys(Subjects,subjectt);
	}
	
	public void Hobbies() {
		click(HobbiesSportsCheckbox);
	}

	public void CurrentAddressText(String address) {
		sendKeys(CurrentAddress,address);
	}
	
	public void SubmitButton() {
		click(SubmitButton);
	}
	
	public Map<String,String> SubDetails() {
		 Map<String, String> submissionMap = new HashMap<>();

		    for (WebElement row : submissionDetails) {

		        List<WebElement> columns = row.findElements(By.tagName("td"));

		        if (columns.size() == 2) {

		            String key = columns.get(0).getText().trim();
		            String value = columns.get(1).getText().trim();

		            submissionMap.put(key, value);
		        }
		    }

		    return submissionMap;
	

}
}
