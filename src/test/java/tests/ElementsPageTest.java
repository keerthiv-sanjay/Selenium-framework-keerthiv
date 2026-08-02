package tests;

import java.util.Arrays;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ElementsPage;
import pages.HomePage;
import utilities.DataProviders;
import utilities.ExpectedPropertyReader;
import utilities.Log;

public class ElementsPageTest extends BaseTest {

	private static final Logger logger = Log.logger(ElementsPageTest.class);

	@Test(priority = 1, enabled = false, description = "Elements Page Navigation")
	public void ElementsPageNavigation() throws InterruptedException {
		HomePage hp = new HomePage(driver);
		ElementsPage ep = new ElementsPage(driver);

		hp.ElementsSectionClick();
		ep.TextBoxNavigation();

		List<String> result = ep.TextBoxValidation(ExpectedPropertyReader.get("name"), ExpectedPropertyReader.get("email"), ExpectedPropertyReader.get("city"),
				ExpectedPropertyReader.get("district"));

		Assert.assertEquals(result.get(0), ExpectedPropertyReader.get("namee"));
		Assert.assertEquals(result.get(1), ExpectedPropertyReader.get("emaill"));
		Assert.assertEquals(result.get(2), ExpectedPropertyReader.get("addresss"));
		Assert.assertEquals(result.get(3), ExpectedPropertyReader.get("permaddress"));

	}

	@Test(priority = 2, enabled = true, description = "Check Box Validation")
	public void CheckBxxValidation() throws InterruptedException {
		HomePage hp = new HomePage(driver);
		ElementsPage ep = new ElementsPage(driver);

		hp.ElementsSectionClick();
		ep.CheckBoxNavigation();
		ep.CheckBoxValidation();

		List<String> result = ep.CheckBoxValidationResults();

		//Assert.assertTrue(result.contains(ExpectedPropertyReader.get("notess")));
		Assert.assertTrue(result.contains(ExpectedPropertyReader.get("wordFile")));

	}

	@Test(priority = 3, enabled = false, description = "Radio Button Page Validation")
	public void RadioButtonValidation() {
		HomePage hp = new HomePage(driver);
		ElementsPage ep = new ElementsPage(driver);

		hp.ElementsSectionClick();
		ep.RadioButtonNavigation();

		Assert.assertEquals(true, ep.YesRadioButtonValidation());
		Assert.assertEquals("Yes", ep.YesRadioButtonText());

		Assert.assertEquals(true, ep.ImpressiveRadioButtonValidation());
		Assert.assertEquals(ExpectedPropertyReader.get("impressive"), ep.ImpressiveRadioButtonText());

	}

	@Test(priority = 4, enabled = false, description = "Buttons Page Validation")
	public void ButtonsValidation() {
		HomePage hp = new HomePage(driver);
		ElementsPage ep = new ElementsPage(driver);

		hp.ElementsSectionClick();
		ep.ButtonBoxNavigation();
		List<String> Names = ep.ButtonBoxValidation();
		for (String GotNames : Names) {
			logger.info(GotNames);
		}
		List<String> expectedNames = Arrays.asList(ExpectedPropertyReader.get("doubleClick"),ExpectedPropertyReader.get("rightClick"),
				ExpectedPropertyReader.get("singleClick"));
		Assert.assertEquals(true, Names.containsAll(expectedNames));
	}

	@Test(priority = 5, enabled = false, description = "Web Tables Page Validation" , dataProvider = "ElementsPage", dataProviderClass = DataProviders.class)
	public void WebtablesValidation(String name ,String name2 ,String email ,String dept ,String age ,String salary) {
		HomePage hp = new HomePage(driver);
		ElementsPage ep = new ElementsPage(driver);

		hp.ElementsSectionClick();
		ep.WebTablesNavigation();
		Assert.assertEquals("Web Tables", ep.WebTablesHeadingValidation());
		List<WebElement> Details = ep.WebTablesValidation( ExpectedPropertyReader.get("name"), ExpectedPropertyReader.get("secondName"),
				ExpectedPropertyReader.get("email"), ExpectedPropertyReader.get("dept"), ExpectedPropertyReader.get("age"), ExpectedPropertyReader.get("salary"));
		
		
		
		System.out.println(Details.get(0).getText()+" " + ExpectedPropertyReader.get("name"));
		System.out.println(Details.get(1).getText()+" " +ExpectedPropertyReader.get("secondName"));
		System.out.println(Details.get(2).getText()+" " + ExpectedPropertyReader.get("age"));
		System.out.println(Details.get(3).getText()+" " + ExpectedPropertyReader.get("email"));
		System.out.println(Details.get(4).getText()+" " + ExpectedPropertyReader.get("salary"));
		System.out.println(Details.get(5).getText()+" " + ExpectedPropertyReader.get("dept"));
		
		
		Assert.assertEquals(Details.get(0).getText(), ExpectedPropertyReader.get("name"));
		Assert.assertEquals(Details.get(1).getText(),ExpectedPropertyReader.get("secondName"));
		Assert.assertEquals(Details.get(2).getText(), ExpectedPropertyReader.get("age"));
		Assert.assertEquals(Details.get(3).getText(), ExpectedPropertyReader.get("email"));
		Assert.assertEquals(Details.get(4).getText(), ExpectedPropertyReader.get("salary"));
		Assert.assertEquals(Details.get(5).getText(), ExpectedPropertyReader.get("dept"));
		List<WebElement> Details2 = ep.WebTablesEditValidation(name, name2, email, dept, age,salary);
		Assert.assertEquals(Details2.get(0).getText(), name);
		Assert.assertEquals(Details2.get(1).getText(), name2);
		Assert.assertEquals(Details2.get(2).getText(), age);
		Assert.assertEquals(Details2.get(3).getText(), email);
		Assert.assertEquals(Details2.get(4).getText(), salary);
		Assert.assertEquals(Details2.get(5).getText(), dept);
	}

	@Test(priority = 6, enabled = false, description = "Web Tables Page Validation")
	public void LinksValidation() {
		HomePage hp = new HomePage(driver);
		ElementsPage ep = new ElementsPage(driver);

		hp.ElementsSectionClick();
		ep.LinksNavigation();
		Assert.assertEquals(ExpectedPropertyReader.get("links"), ep.LinksHeadingValidation());
		String currentHandle = ep.LinksValidation();
		logger.info(currentHandle);
		ep.MainWindowSwitchBack(currentHandle);
		// Assert.assertEquals(hp.Title(),"demosite");

		Assert.assertEquals(ExpectedPropertyReader.get("links"), ep.LinksHeadingValidation());
		String currentHandle1 = ep.DynamicLinkValidation();
		logger.info(currentHandle1);
		ep.MainWindowSwitchBack(currentHandle1);
		Assert.assertEquals(ExpectedPropertyReader.get("links"), ep.LinksHeadingValidation());

	}

}
