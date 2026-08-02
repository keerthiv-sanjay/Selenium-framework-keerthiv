
package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ExpectedPropertyReader {

    private static Properties prop = new Properties();

    static {
        try {
            FileInputStream fis = new FileInputStream(
                System.getProperty("user.dir")
                + "/src/test/resources/expected.properties");

            prop.load(fis);

        } catch (Exception e) {
            throw new RuntimeException("Unable to load expected.properties", e);
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }
}