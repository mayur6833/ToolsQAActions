package A_ElementSectionTestCase;

import org.testng.annotations.Test;

import A_ElementsSection.Aa_TextBoxObjectClass;
import A_ElementsSection.Ae_ButtonsObjectClass;
import BaseClass.BaseLogin;
import BaseClass.RetryAnalyzer;

public class Ae_ButtonsTestClass extends BaseLogin 
{
	public Aa_TextBoxObjectClass obj1;
	public Ae_ButtonsObjectClass obj2;
	
	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void Element_Buttons()
	{
		obj1 = new Aa_TextBoxObjectClass(driver);
		obj1.clickOnElementsSection();
		
		obj2 =new Ae_ButtonsObjectClass(driver);
		obj2.buttonsLogic();
	}
}
