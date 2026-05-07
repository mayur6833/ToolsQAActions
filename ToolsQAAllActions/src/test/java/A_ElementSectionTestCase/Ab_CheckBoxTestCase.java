package A_ElementSectionTestCase;

import org.testng.annotations.Test;

import A_ElementsSection.Aa_TextBoxObjectClass;
import A_ElementsSection.Ab_CheckBoxObjectClass;
import BaseClass.BaseLogin;
import BaseClass.RetryAnalyzer;

public class Ab_CheckBoxTestCase extends BaseLogin
{
	public Aa_TextBoxObjectClass obj1;
	public Ab_CheckBoxObjectClass obj2;
	
	@Test(retryAnalyzer = RetryAnalyzer.class, groups = {"Sanity"})
	public void Element_Checkbox()
	{
		obj1 = new Aa_TextBoxObjectClass(driver);
		obj2 = new Ab_CheckBoxObjectClass(driver);
		
		obj1.clickOnElementsSection();
		obj2.checkBoxLogic();
	}
}
