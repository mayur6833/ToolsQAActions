package B_FormsSectionTestCase;

import org.testng.annotations.Test;

import B_FormsSection.Ba_PracticeFormObjectClass;
import BaseClass.BaseLogin;
import BaseClass.RetryAnalyzer;

public class Ba_PracticeFormTestClass extends BaseLogin 
{
	public Ba_PracticeFormObjectClass obj;
	
	@Test(retryAnalyzer = RetryAnalyzer.class, groups = {"Sanity", "Regression"})
	public void Forms_PracticeForm() throws Exception
	{
		obj = new Ba_PracticeFormObjectClass(driver);
		obj.navigateTPracticeForm();
		obj.formLogic("Priya", "Dev", "priya@gmail.com", "0198765788", "Pharmacy", "Pune");
	}
}
