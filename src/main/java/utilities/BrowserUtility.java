package utilities;

import org.openqa.selenium.WebDriver;

public class BrowserUtility {

    public static void refresh(WebDriver driver) {
        driver.navigate().refresh();
    }

    public static void back(WebDriver driver) {
        driver.navigate().back();
    }

    public static void forward(WebDriver driver) {
        driver.navigate().forward();
    }

    public static void openUrl(WebDriver driver, String url) {
        driver.get(url);
    }

    public static String getCurrentUrl(WebDriver driver) {
        return driver.getCurrentUrl();
    }

    public static String getTitle(WebDriver driver) {
        return driver.getTitle();
    }

    public static void maximize(WebDriver driver) {
        driver.manage().window().maximize();
    }

    public static void minimize(WebDriver driver) {
        driver.manage().window().minimize();
    }

    public static void fullscreen(WebDriver driver) {
        driver.manage().window().fullscreen();
    }

    public static void deleteAllCookies(WebDriver driver) {
        driver.manage().deleteAllCookies();
    }

    public static void close(WebDriver driver) {
        driver.close();
    }

    public static void quit(WebDriver driver) {
        driver.quit();
    }
}