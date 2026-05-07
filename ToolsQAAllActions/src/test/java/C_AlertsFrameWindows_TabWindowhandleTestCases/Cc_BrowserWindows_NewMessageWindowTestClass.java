package C_AlertsFrameWindows_TabWindowhandleTestCases;

import org.testng.annotations.Test;

import BaseClass.BaseLogin;
import BaseClass.RetryAnalyzer;
import C_AlertsFrameWindows_TabWindowhandle.Ca_BrowserWindows_NewTabObjectClass;
import C_AlertsFrameWindows_TabWindowhandle.Cc_BrowserWindows_NewMessageWindowObjectClass;

public class Cc_BrowserWindows_NewMessageWindowTestClass extends BaseLogin 
{
	public Ca_BrowserWindows_NewTabObjectClass obj1;
	public Cc_BrowserWindows_NewMessageWindowObjectClass obj2;
	
	@Test(retryAnalyzer = RetryAnalyzer.class, priority = 1)
	public void BrowserWindows_NewMessageWindow()
	{
		obj1 = new Ca_BrowserWindows_NewTabObjectClass(driver);
		obj1.clickOnAlertFrameANDWindows();
		obj1.clickOnAlertFrameANDWindow_BrowserAndWindows();
		
		obj2 = new Cc_BrowserWindows_NewMessageWindowObjectClass(driver);
		obj2.BrowserWindows_NewWindowMessage();
	}
}
