package A_ElementSectionTestCase;

import org.testng.annotations.Test;

import A_ElementsSection.Aa_TextBoxObjectClass;
import A_ElementsSection.Af_UplaodAndDowloadObjectClass;
import BaseClass.BaseLogin;
import BaseClass.RetryAnalyzer;

public class Af_UploadAndDownloadTestClass extends BaseLogin
{
	public Aa_TextBoxObjectClass obj1;
	public Af_UplaodAndDowloadObjectClass obj2;
	
	@Test(retryAnalyzer = RetryAnalyzer.class, groups = {"Sanity"})
	public void Element_UploadAndDownloadFile()
	{
		obj1 = new Aa_TextBoxObjectClass(driver);
		obj1.clickOnElementsSection();
		
		obj2 = new Af_UplaodAndDowloadObjectClass(driver);
		obj2.uploadAndDownloadFileLogic();
	}
}
