package Listeners;

import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestNGListeners implements IInvokedMethodListener {
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        System.out.println("Started");
    }

    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        System.out.println("Finished");
    }


    }


