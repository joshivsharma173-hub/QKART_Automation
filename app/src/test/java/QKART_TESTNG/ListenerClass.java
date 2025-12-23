package QKART_TESTNG;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerClass implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        QKART_Tests.takeScreenshot(QKART_Tests.driver, "On Test Start", result.getName());
        
    }
    @Override
    public void onTestFailure(ITestResult result) {
        // TODO Auto-generated method stub
        QKART_Tests.takeScreenshot(QKART_Tests.driver, "On Test Failure", result.getName());
        
    }


    @Override
    public void onTestSuccess(ITestResult result) {
        // TODO Auto-generated method stub
        QKART_Tests.takeScreenshot(QKART_Tests.driver, "On Test Success", result.getName());
        
    }
}
