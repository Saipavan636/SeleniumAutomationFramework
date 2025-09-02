package Testng_listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

 public class TestNGListeners implements ITestListener
 
 {
		public void OnTestStart(ITestResult result)
		{
			System.out.println("Test started: " + result.getName());
		}
		
		public void OnTestSuccess(ITestResult result)
		{
			System.out.println("Test success: " + result.getName());
		}
		
		public void OnTestFailure(ITestResult result)
		{
			System.out.println("Test failed: " + result.getName());
		}
}
