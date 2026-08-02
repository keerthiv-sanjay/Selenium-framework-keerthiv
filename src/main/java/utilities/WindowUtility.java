package utilities;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WindowUtility {

    public static String getWindowHandle(WebDriver driver) {
        return driver.getWindowHandle();
    }

    public static Set<String> getAllWindowHandles(WebDriver driver) {
        return driver.getWindowHandles();
    }

    public static void switchToWindow(WebDriver driver, String windowHandle) {
        driver.switchTo().window(windowHandle);
    }

    public static void switchToNewWindow(WebDriver driver, String parentWindow) {

        for (String window : driver.getWindowHandles()) {

            if (!window.equals(parentWindow)) {

                driver.switchTo().window(window);
                break;

            }
        }
    }

    public static void closeCurrentWindow(WebDriver driver) {
        driver.close();
    }

    public static void closeCurrentWindowAndSwitchBack(WebDriver driver,
                                                       String parentWindow) {

        driver.close();
        driver.switchTo().window(parentWindow);

    }

    public static int getWindowCount(WebDriver driver) {
        return driver.getWindowHandles().size();
    }
}