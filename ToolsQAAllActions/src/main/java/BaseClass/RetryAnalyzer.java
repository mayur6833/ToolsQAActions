package BaseClass;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer
{
	int count = 0;
	int retryCount = 2;
	String lastTestCaseName = "";
	
	@Override
	public boolean retry(ITestResult result) 
	{
		if(!result.getName().equals(lastTestCaseName))
		{
			count = 0;
			lastTestCaseName = result.getName();
		}
		
		if(count < retryCount)
		{
			count++;
			System.out.println("Retrying test: " + result.getName() + " | Attempt: " + count);
			return true;
		}
		return false;
	}
}