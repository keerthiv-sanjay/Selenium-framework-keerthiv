package stepdefinitions;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import base.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.FormsPage;
import pages.HomePage;
import utilities.DriverFactory;

public class FormPageSteps extends BaseTest {

	HomePage hp = new HomePage(DriverFactory.getDriver());
	FormsPage fp = new FormsPage(DriverFactory.getDriver());
	
	@Given("User launches the browser")
	public void user_launches_the_browser() {


	}

	@When("Navigate to Forms Page")
	public void Navigate_to_Forms_Page() {
		hp.FormsSectionClick();
		fp.PracticeFormSectionClick();
	}

	@When("User enters first name {string}")
	public void user_enters_first_name(String firstName) {
		fp.FirstNameEnter(firstName);
	}
	
	@When("User enters last name {string}")
	public void user_enters_last_name(String lastName) {
		fp.LastNameEnter(lastName);
	}

	@When("User enters email {string}")
	public void user_enters_email(String email) {
		fp.EmailTextEnter(email);
	    
	}
	@When("User selects gender as Male")
	public void user_selects_gender_as_male() {
	    fp.SelectMaleCheckbox();
	    
	}
	@When("User enters mobile number {string}")
	public void user_enters_mobile_number(String mobileNum) {
	    fp.MobileNumText(mobileNum);
	    
	}
	@When("User enters current address {string}")
	public void user_enters_current_address(String address) {
	   fp.CurrentAddressText(address);
	    
	}
	@When("User clicks Submit")
	public void user_clicks_submit() {
	   fp.SubmitButton();
	    
	}
	@Then("Submission should be successful")
	public void submission_should_be_successful() {
	  
		Map<String, String> actualData = fp.SubDetails();

		System.out.println(actualData);
		
		Assert.assertEquals(actualData.get("Student Name"), "Keerthiv Sanjay");
		Assert.assertEquals(actualData.get("Student Email"), "keerthiv@test.com");
		Assert.assertEquals(actualData.get("Gender"), "Male");
		Assert.assertEquals(actualData.get("Address"), "Coimbatore");
	}
	
}
