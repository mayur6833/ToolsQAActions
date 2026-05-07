package D_AlertsFrameWindows_AlertTestCase;

import org.testng.annotations.Test;

import BaseClass.BaseLogin;
import BaseClass.RetryAnalyzer;
import C_AlertsFrameWindows_TabWindowhandle.Ca_BrowserWindows_NewTabObjectClass;
import D_AlertsFrameWindows_Alerts.Da_AlertsActionsObjectClass;

public class Da_AlertActionTestClass extends BaseLogin
{
	public Ca_BrowserWindows_NewTabObjectClass obj1;
	public Da_AlertsActionsObjectClass obj2;
	
	@Test(retryAnalyzer = RetryAnalyzer.class, priority = 1,groups = {"Regression"})
	public void AlertsFrameANDWindows_Alerts() throws Exception
	{
		obj1 = new Ca_BrowserWindows_NewTabObjectClass(driver);
		obj1.clickOnAlertFrameANDWindows();
		
		obj2 = new Da_AlertsActionsObjectClass(driver);
		obj2.clickOnAlertFrameANDWindow_Alerts();
		
		obj2.A_normalAlert();
		obj2.B_timerAlert();
		obj2.C_confirmAlert();
		obj2.D_promptAlert();
	}
}
