package B_FormsSection;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Ba_PracticeFormObjectClass 
{
	private WebDriver driver;
	private WebDriverWait wait;
	
	public Ba_PracticeFormObjectClass(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	@FindBy(xpath = "//div[normalize-space()='Forms']")
	WebElement clickOnForms;
	
	@FindBy(xpath = "//span[contains(text(),'Practice Form')]")
	WebElement clickOnPracticeForm;
	
	@FindBy(id = "firstName")
	WebElement firstName;
	
	@FindBy(id = "lastName")
	WebElement lastname;
	
	@FindBy(id = "userEmail")
	WebElement email;
	
	@FindBy(id = "gender-radio-2")
	WebElement gender;
	
	@FindBy(id = "userNumber")
	WebElement Mobile;
	
	@FindBy(id = "dateOfBirthInput") //06 Oct 1999
	WebElement dateOfBirth;
	@FindBy(className = "react-datepicker__month-select")
	WebElement Month;
	@FindBy(className = "react-datepicker__year-select")
	WebElement year;
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[5]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/div[1]/div[2]/div[2]/div[2]/div[4]")
	WebElement date;
	
	@FindBy(id = "subjectsInput")
	WebElement Subjects;
	
	@FindBy(id = "hobbies-checkbox-1")
	WebElement hobbies;
	
	@FindBy(id = "uploadPicture")
	WebElement picture;
	
	@FindBy (id = "currentAddress")
	WebElement currentAddress;
	
	@FindBy(id = "react-select-3-placeholder")
	WebElement state;
	
	@FindBy(id = "city")
	WebElement chooseCity;
	
	@FindBy(id = "submit")
	WebElement submit;
	
	public void navigateTPracticeForm()
	{
		//Select Form 
		WebElement selectFormSection = wait.until(ExpectedConditions.visibilityOf(clickOnForms));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", selectFormSection);
		
		//Select Practice Form
		WebElement selectPracticeForm = wait.until(ExpectedConditions.visibilityOf(clickOnPracticeForm));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", selectPracticeForm);
	}
	
	public void formLogic(String Fname,String Lname,String mailID,String MobNo,String sub,String Address) throws Exception
	{
		//Name
		wait.until(ExpectedConditions.visibilityOf(firstName)).sendKeys(Fname);
		
		//LastName
		wait.until(ExpectedConditions.visibilityOf(lastname)).sendKeys(Lname);
		
		//Mail ID
		wait.until(ExpectedConditions.visibilityOf(email)).sendKeys(mailID);
		
		//Gender
		WebElement selectGender = wait.until(ExpectedConditions.visibilityOf(gender));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", selectGender);
		
		wait.until(ExpectedConditions.visibilityOf(Mobile)).sendKeys(MobNo);
		
		//DOB
		WebElement selectDOB = wait.until(ExpectedConditions.visibilityOf(dateOfBirth));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", selectDOB);
		//Selectmonth
		WebElement selectMonth = wait.until(ExpectedConditions.visibilityOf(Month));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", selectMonth);
		Select scM = new Select(selectMonth);
		scM.selectByValue("9");
		//SelectYear
		WebElement selectYear = wait.until(ExpectedConditions.visibilityOf(year));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", selectYear);
		Select scY = new Select(selectYear);
		scY.selectByValue("1999");
		//Date
		WebElement selectDate = wait.until(ExpectedConditions.visibilityOf(date));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", selectDate);
		
		wait.until(ExpectedConditions.visibilityOf(Subjects)).sendKeys(sub);
		
		WebElement selectHobbie = wait.until(ExpectedConditions.visibilityOf(hobbies));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", selectHobbie);
		
		WebElement chooseFile = wait.until(ExpectedConditions.visibilityOf(picture));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", chooseFile);
		String FilePath = "C:\\Users\\Mahindarr\\Desktop\\Fresher Resume\\Mahendra_Yadav.pdf";
		chooseFile.sendKeys(FilePath);
		
		wait.until(ExpectedConditions.visibilityOf(currentAddress)).sendKeys(Address);
		
		//SelectState (Pending)
//		WebElement selectState = wait.until(ExpectedConditions.visibilityOf(state));
//		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", selectState);
////	Select selectS = new Select(selectState);
////    selectS.selectByVisibleText("NCR");
//		List<WebElement> states = selectS.getOptions();
//		String s1 = "Haryana";
//		for (int i = 0; i < states.size(); i++) {
//			if(states.get(i).getText().equalsIgnoreCase(s1))
//			{
//				states.get(i).click();
//				break;
//			}
//		}
		//SelectCity (Pending)
//		WebElement selectCity = wait.until(ExpectedConditions.visibilityOf(chooseCity));
//		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", selectCity);
////    Select selectC = new Select(selectCity);
////	selectC.selectByVisibleText("Delhi");
//		List<WebElement> citys = selectC.getOptions();
//		String s2 = "Panipat";
//		for (int i = 0; i < citys.size(); i++) 
//		{
//			if(citys.get(i).getText().equalsIgnoreCase(s2))
//			{
//				citys.get(i).click();
//				break;
//			}
//		}
		
		WebElement submitBtn = wait.until(ExpectedConditions.visibilityOf(submit));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", submitBtn);
	}
}
