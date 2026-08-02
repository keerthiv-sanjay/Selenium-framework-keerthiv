package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	private static ExtentReports extent;

	public static ExtentReports getExtentReport() {

		if (extent == null) {

			// Report location
			String reportPath = System.getProperty("user.dir") + "/Reports/ExtentReport.html";

			ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

			// Report Name
			spark.config().setReportName("Selenium Automation Framework Execution Report");

			// Browser Title
			spark.config().setDocumentTitle("Selenium Framework");

			extent = new ExtentReports();

			extent.attachReporter(spark);

			// Additional Information
			extent.setSystemInfo("Tester", "Keerthiv Sanjay");
			extent.setSystemInfo("Environment", "QA");
			extent.setSystemInfo("Browser", "Chrome");

		}

		return extent;

	}

}