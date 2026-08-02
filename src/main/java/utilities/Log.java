package utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log {

    /**
     * Returns Logger object for the given class
     */
    public static Logger logger(Class<?> cls) {
        return LogManager.getLogger(cls);
    }

}