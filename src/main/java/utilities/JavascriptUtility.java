package utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavascriptUtility {

    public static void clickUsingJS(WebDriver driver,
                                    WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].click();", element);

    }

    public static void scrollIntoView(WebDriver driver,
                                      WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element);

    }

    public static void scrollToTop(WebDriver driver) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollTo(0,0);");

    }

    public static void scrollToBottom(WebDriver driver) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollTo(0,document.body.scrollHeight);");

    }

    public static void scrollBy(WebDriver driver,
                                int x,
                                int y) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(arguments[0],arguments[1]);",
                x, y);

    }

}