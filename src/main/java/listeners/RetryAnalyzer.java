package listeners; 

import org.testng.IRetryAnalyzer; 
import org.testng.ITestResult; 

public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;
    private static final int MAX_RETRY_COUNT = 3;

    @Override
    public boolean retry(ITestResult result) {
        if (!result.isSuccess()) {
            if (retryCount < MAX_RETRY_COUNT) {
                retryCount++;
                System.out.println("Retrying test: "
                        + result.getMethod().getMethodName()
                        + " → Attempt: " + retryCount + " of " + MAX_RETRY_COUNT);
                return true;
            }
        }
        retryCount = 0;
        return false;
    }
}