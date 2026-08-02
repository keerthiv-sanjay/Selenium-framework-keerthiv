package utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {

	String excelPath = System.getProperty("user.dir") + "/src/test/resources/TestData.xlsx";

	/**
	 * DataProvider supplies test data to TestNG.
	 *
	 * Every row in Excel becomes one execution of the test.
	 */
	@DataProvider(name = "LoginData")

	public Object[][] loginData() {

		System.out.println("========== DataProvider Started ==========");

		ExcelUtility excel = new ExcelUtility(excelPath);

		excel.setSheet("HomePage");

		Object[][] data = excel.getSheetData();
		excel.closeWorkbook();
		return data;

	}

	@DataProvider(name = "ElementsPage")
	public Object[][] elementsPageData() {

		ExcelUtility excel = new ExcelUtility(excelPath);
		excel.setSheet("ElementsPage");

		Object[][] data = excel.getSheetData();
		excel.closeWorkbook();

		return data;
	}

}