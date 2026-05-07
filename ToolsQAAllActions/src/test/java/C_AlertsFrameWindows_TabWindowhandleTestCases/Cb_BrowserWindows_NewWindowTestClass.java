package C_AlertsFrameWindows_TabWindowhandleTestCases;

import org.testng.annotations.Test;

import BaseClass.BaseLogin;
import BaseClass.RetryAnalyzer;
import C_AlertsFrameWindows_TabWindowhandle.Ca_BrowserWindows_NewTabObjectClass;
import C_AlertsFrameWindows_TabWindowhandle.Cb_BrowserWindows_NewWindowObjectClass;

public class Cb_BrowserWindows_NewWindowTestClass extends BaseLogin
{
	public Ca_BrowserWindows_NewTabObjectClass obj1;
	public Cb_BrowserWindows_NewWindowObjectClass obj2;
	
	@Test(retryAnalyzer = RetryAnalyzer.class, priority = 1)
	public void BrowserWindows_NewWindow()
	{
		obj1 = new Ca_BrowserWindows_NewTabObjectClass(driver);
		obj1.clickOnAlertFrameANDWindows();
		obj1.clickOnAlertFrameANDWindow_BrowserAndWindows();
		
		obj2 = new Cb_BrowserWindows_NewWindowObjectClass(driver);
		obj2.BrowserWindows_NewWindow();
	}
}
