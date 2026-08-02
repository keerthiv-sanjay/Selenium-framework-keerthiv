package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FrameUtility {

    public static void switchToFrame(WebDriver driver,
                                     int index) {

        driver.switchTo().frame(index);

    }

    public static void switchToFrame(WebDriver driver,
                                     String nameOrId) {

        driver.switchTo().frame(nameOrId);

    }

    public static void switchToFrame(WebDriver driver,
                                     WebElement frame) {

        driver.switchTo().frame(frame);

    }

    public static void switchToParentFrame(WebDriver driver) {

        driver.switchTo().parentFrame();

    }

    public static void switchToDefaultContent(WebDriver driver) {

        driver.switchTo().defaultContent();

    }

}