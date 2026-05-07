package A_ElementSectionTestCase;

import org.testng.annotations.Test;

import A_ElementsSection.Aa_TextBoxObjectClass;
import BaseClass.BaseLogin;
import BaseClass.RetryAnalyzer;

public class Aa_TextBoxTestClass extends BaseLogin
{
	public Aa_TextBoxObjectClass obj;
	
	@Test(retryAnalyzer = RetryAnalyzer.class, groups = {"Sanity"})
	public void Element_Textbox()
	{
		obj = new Aa_TextBoxObjectClass(driver);
		obj.clickOnElementsSection();
		obj.textboxlogic("Rohan", "rohan@gmail.com", "Pune,Maharshtra", "Pune,Maharshtra");
	}
}
