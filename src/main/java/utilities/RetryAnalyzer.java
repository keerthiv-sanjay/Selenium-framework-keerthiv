package utilities;

import org.apache.logging.log4j.Logger;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import base.BaseTest;

public class RetryAnalyzer implements IRetryAnalyzer {
	
	
	private static final Logger logger = Log.logger(BaseTest.class);

    // Maximum retry count
    private int retryCount = 0;

    // Retry only one additional time
    private static final int MAX_RETRY = 1;

    @Override
    public boolean retry(ITestResult result) {

        if (retryCount < MAX_RETRY) {

            retryCount++;
           
           logger.info("=======================================");
           logger.info("Retry Attempt : " + retryCount);
           logger.info("Test Name     : " + result.getName());
           logger.info("Reason        : " + result.getThrowable());
           logger.info("=======================================");

            return true;
        }

        return false;
    }

}