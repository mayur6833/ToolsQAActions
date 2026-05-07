package C_AlertsFrameWindows_TabWindowhandleTestCases;

import org.testng.annotations.Test;

import BaseClass.BaseLogin;
import BaseClass.RetryAnalyzer;
import C_AlertsFrameWindows_TabWindowhandle.Ca_BrowserWindows_NewTabObjectClass;

public class Ca_BrowserWindows_NewTabTestClass extends BaseLogin
{
	public Ca_BrowserWindows_NewTabObjectClass obj ;
	
	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void BrowserWindows_NewTab()
	{
		obj = new Ca_BrowserWindows_NewTabObjectClass(driver);
		obj.clickOnAlertFrameANDWindows();
		obj.clickOnAlertFrameANDWindow_BrowserAndWindows();
		obj.BrowserWindows_NewTab();
	}
}
