package utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {

	public static String captureScreenshot(WebDriver driver, String testName) {

		System.out.println("Driver = " + driver);

		System.out.println("Title = " + driver.getTitle());

		String folderPath = System.getProperty("user.dir") + "/Screenshots";

		File folder = new File(folderPath);

		if (!folder.exists()) {
			folder.mkdirs();
		}

		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

		String destination = folderPath + "/" + testName + "_" + timestamp + ".png";

		try {

			File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

			FileHandler.copy(source, new File(destination));

		} catch (Exception e) {
			System.out.println("Screenshot failed");
			e.printStackTrace();

		}

		return new File(destination).getAbsolutePath();
	}

	public static byte[] captureScreenshotBytes(WebDriver driver) {

		System.out.println("Driver = " + driver);
		System.out.println("Title = " + driver.getTitle());
		System.out.println("URL = " + driver.getCurrentUrl());

		return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

	}
}