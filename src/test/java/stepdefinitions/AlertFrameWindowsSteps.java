package stepdefinitions;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AlertFrameWindowsPage;
import pages.HomePage;
import tests.ElementsPageTest;
import utilities.AlertUtility;
import utilities.DriverFactory;
import utilities.ExpectedPropertyReader;
import utilities.Log;

public class AlertFrameWindowsSteps {

	private static final Logger logger = Log.logger(ElementsPageTest.class);
	HomePage hp = new HomePage(DriverFactory.getDriver());
	AlertFrameWindowsPage ap =new AlertFrameWindowsPage(DriverFactory.getDriver());

	@When("Navigate to AlertFrameWindows Page")
	public void Navigate_to_Forms_Page() {
		hp.AlertFrameWindowsClick();
	}

	// Scenario : 1

	@And("User opens the Browser Windows Page")
	public void user_opens_the_browser_windows_page() {
		ap.OpenBrowserWindowSection();

	}

	@And("User clicks the new tab")
	public void user_clicks_the_new_tab() {
	}

	@Then("User returns to the parent tab {string}")
	public void user_returns_to_the_parent_tab(String Parenttitle) {
		String ParentTitle = ap.newTabValidation();
        Assert.assertEquals(ParentTitle,Parenttitle );
	}

	/// Scenario 2 :
	///

	@Then("User clicks the new window and verifies return to parent window {string}")
	public void verifies_whether_he_is_on_the_parent_window(String Parenttitle) {
		String ParentTitle = ap.newWindowValidation();
        Assert.assertEquals(ParentTitle,Parenttitle );

	}

	///// Scenario 3

	@When("User clicks the new window message and verifies return to parent window {string}")
	public void user_clicks_the_new_window_message_and_verifies_return_to_parent_window(String Parenttitle) {
		String ParentTitle = ap.newWindowMessageValidation();
        Assert.assertEquals(ParentTitle,Parenttitle );
	}

	/// Scenario 4
	@When("User opens the Alert Windows Page")
	public void user_opens_the_alert_windows_page() {
		ap.OpenAlertsSection();

	}

	@When("User clicks the see alert type")
	public void user_clicks_the_see_alert_type() {
		String Alert_name = ap.SeeAlertClick();
		logger.info("Alert Name is " + Alert_name);	
		Assert.assertEquals(Alert_name, ExpectedPropertyReader.get("alertname"));
	}

	@When("User clicks the confirm box type")
	public void user_clicks_the_confirm_box_type() {
		ap.ConfirmAlertClick();
		String Text2 = ap.confirmAlertText();
		logger.info("Confirm Text is " + Text2);	
		Assert.assertEquals(Text2, ExpectedPropertyReader.get("cnfrmname"));
		
	}

	@Then("User clicks the prompt box type {string}")
	public void user_clicks_the_prompt_box_type(String name) {
		String Promtname = ap.PromptAlertClick(name);
		Assert.assertEquals(Promtname, "You entered aaaaaaaaaaaaaaaaaaaa" + name);
	}

///////         Scenario 5 : 

	@When("User opens the Nested Frames Page")
	public void user_opens_the_nested_frames_page() {
		ap.OpenNestedFramesPage();

	}

	@When("User navigates to parent frame {string}")
	public void user_navigates_to_parent_frame(String Pframe) {
		String text7= ap.ParentFrameNavigation();
		Assert.assertEquals(text7, Pframe);
	}

	@When("User navigates to child frame {string}")
	public void user_navigates_to_child_frame(String cframe) {
		String text8= ap.ChildFrameNavigation();
		Assert.assertEquals(text8, cframe);
	}

	@Then("verifies whether the frames are working properly {string}")
	public void verifies_whether_the_frames_are_working_properly(String title) {
		String text8 =ap.nestedFrameValidation();
		Assert.assertEquals(text8, title);
	}

////  Scenario 6
	@And("User opens the Modal Dialog box Page")
	public void user_opens_the_modal_dialog_box_page() {
		ap.OpenModalDialogPage();

	}

	@And("User clicks the small dialog box")
	public void user_clicks_the_small_dialog_box() {
		ap.ClickSmallModelButton();

	}

	@Then("verifies whether the small dialog box is working properly")
	public void verifies_whether_the_small_dialog_box_is_working_properly() {
		String text5 = ap.SmallModelValidation();
		Assert.assertEquals(text5, ExpectedPropertyReader.get("smallname"));

	}

	@And("User clicks the Large dialog box")
	public void user_clicks_the_large_dialog_box() {
		ap.ClickLargeModelButton();

	}

	@Then("verifies whether the Large dialog box is working properly")
	public void verifies_whether_the_large_dialog_box_is_working_properly() {
		String text6 =ap.LargeModelValidation();
		Assert.assertEquals(text6, ExpectedPropertyReader.get("largename"));
	}

}
