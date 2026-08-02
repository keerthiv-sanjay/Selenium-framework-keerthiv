package utilities;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;

public class AlertUtility {

    public static Alert getAlert(WebDriver driver) {
        return driver.switchTo().alert();
    }

    public static void acceptAlert(WebDriver driver) {
        getAlert(driver).accept();
    }

    public static void dismissAlert(WebDriver driver) {
        getAlert(driver).dismiss();
    }

    public static String getAlertText(WebDriver driver) {
        return getAlert(driver).getText();
    }

    public static void sendTextToAlert(WebDriver driver, String text) {
        getAlert(driver).sendKeys(text);
    }
}