package tests;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import utilities.DataProviders;
import utilities.ExpectedPropertyReader;
import utilities.Log;

public class HomePageTest extends BaseTest {

	private static final Logger logger = Log.logger(HomePageTest.class);

	@Test(priority = 1, enabled = true, description = "Title Validation", dataProvider = "LoginData", dataProviderClass = DataProviders.class)
	public void TitleValidation(String title, String elements) {
		HomePage hp = new HomePage(driver); 
		String ptitle = hp.Title();
		logger.info(ptitle);
		Assert.assertEquals(ptitle, title);
		logger.info("the title is" + title);
	}

	@Test(priority = 2, enabled = true, description = "ElementsSectionBox Validation", dataProvider = "LoginData", dataProviderClass = DataProviders.class)
	public void ElementsSectionBoxValidation(String title, String elements) {
		HomePage hp = new HomePage(driver);
		String Elementss = hp.ElementsSectionBox();
		logger.info(Elementss);
		Assert.assertEquals(Elementss, elements);
	}

	@Test(priority = 3, enabled = true, description = "FormsSectionBox Validation")
	public void FormsSectionBoxValidation() {
		HomePage hp = new HomePage(driver);
		String Forms = hp.FormsSectionBox();
		logger.info(Forms);
		Assert.assertEquals(Forms, ExpectedPropertyReader.get("formss"));
	}

	@Test(priority = 4, enabled = true, description = "AlertFrameSectionBox Validation")
	public void AlertFrameSectionBoxValidation() {
		HomePage hp = new HomePage(driver);
		String Alerts = hp.AlertFrameSectionBox();
		logger.info(Alerts);
		Assert.assertEquals(Alerts,ExpectedPropertyReader.get("Alerts"));
	}

	@Test(priority = 5, enabled = true, description = "AlertFrameSectionBox Validation")
	public void WidgetsSectionBoxValidation() {
		HomePage hp = new HomePage(driver);
		String Widgets = hp.WidgetsSectionBox();
		logger.info(Widgets);
		Assert.assertEquals(Widgets, ExpectedPropertyReader.get("widg"));
	}

	@Test(priority = 6, enabled = true, description = "InteractionsSectionBox Validation")
	public void InteractionsSectionBoxValidation() {
		HomePage hp = new HomePage(driver);
		String Interaction = hp.InteractionsSectionBox();
		logger.info(Interaction);
		Assert.assertEquals(Interaction,ExpectedPropertyReader.get("interact"));
	}

	@Test(priority = 7, enabled = true, description = "BookStoreSectionBox Validation")
	public void BookStoreSectionBoxValidation() {
		HomePage hp = new HomePage(driver);
		String BookStore = hp.BookStoreSectionBox();
		logger.info(BookStore);
		Assert.assertEquals(BookStore,ExpectedPropertyReader.get("book"));
	}

}
