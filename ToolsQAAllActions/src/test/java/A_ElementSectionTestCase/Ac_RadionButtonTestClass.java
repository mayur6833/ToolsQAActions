package A_ElementSectionTestCase;

import org.testng.annotations.Test;

import A_ElementsSection.Aa_TextBoxObjectClass;
import A_ElementsSection.Ac_RadioButtonObjectClass;
import BaseClass.BaseLogin;
import BaseClass.RetryAnalyzer;

public class Ac_RadionButtonTestClass extends BaseLogin
{
	public Aa_TextBoxObjectClass obj1;
	public Ac_RadioButtonObjectClass obj2;
	
	
	@Test(retryAnalyzer = RetryAnalyzer.class, groups = {"Sanity"})
	public void Element_RadioButton()
	{
		obj1 = new Aa_TextBoxObjectClass(driver);
		obj1.clickOnElementsSection();
		
		obj2 = new Ac_RadioButtonObjectClass(driver);
		obj2.radiobuttonLogic();
	}
}
