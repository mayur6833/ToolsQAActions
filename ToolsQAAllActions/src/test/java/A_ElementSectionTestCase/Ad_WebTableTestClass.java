package A_ElementSectionTestCase;

import org.testng.annotations.Test;

import A_ElementsSection.Aa_TextBoxObjectClass;
import A_ElementsSection.Ad_WebTableObjectClass;
import BaseClass.BaseLogin;
import BaseClass.RetryAnalyzer;

public class Ad_WebTableTestClass extends BaseLogin
{
	public Aa_TextBoxObjectClass obj1;
	public Ad_WebTableObjectClass obj2;
	
	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void Element_WebTable()
	{
		obj1 = new Aa_TextBoxObjectClass(driver);
		obj1.clickOnElementsSection();
		
		obj2 = new Ad_WebTableObjectClass(driver);
		obj2.webTableLogic("Rohit", "pawar", "rohit@gmail.com", "31", "45254.98", "Quality Assurance");
	}
}
