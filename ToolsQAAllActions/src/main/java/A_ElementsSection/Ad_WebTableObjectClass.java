package A_ElementsSection;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Ad_WebTableObjectClass 
{
	private WebDriver driver;
	private WebDriverWait wait;
	
	public Ad_WebTableObjectClass(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	@FindBy(xpath = "//span[contains(text(),'Web Tables')]")
	WebElement selectElement_WebTable;
	
	@FindBy(id = "addNewRecordButton")
	WebElement clickOnAdd;
	
	@FindBy(id = "firstName")
	WebElement firstName;
	
	@FindBy(id = "lastName")
	WebElement lastName;
	
	@FindBy(id = "userEmail")
	WebElement Email;
	
	@FindBy(id = "age")
	WebElement Age;
	
	@FindBy(id = "salary")
	WebElement Salary;
	
	@FindBy(id = "department")
	WebElement departments;
	
	@FindBy(id = "submit")
	WebElement submiButton;
	
	public void webTableLogic(String fName, String lName, String mailID, String AGE, String PaySalary, String departmentName )
	{
		WebElement selectWebTableElement = wait.until(ExpectedConditions.visibilityOf(selectElement_WebTable));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", selectWebTableElement);
		
		WebElement clickOnAddButton = wait.until(ExpectedConditions.visibilityOf(clickOnAdd));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", clickOnAddButton);
		
		wait.until(ExpectedConditions.visibilityOf(firstName)).sendKeys(fName);
		wait.until(ExpectedConditions.visibilityOf(lastName)).sendKeys(lName);
		wait.until(ExpectedConditions.visibilityOf(Email)).sendKeys(mailID);
		wait.until(ExpectedConditions.visibilityOf(Age)).sendKeys(AGE);
		wait.until(ExpectedConditions.visibilityOf(Salary)).sendKeys(PaySalary);
		wait.until(ExpectedConditions.visibilityOf(departments)).sendKeys(departmentName);
		
		WebElement clickOnSubmit = wait.until(ExpectedConditions.visibilityOf(submiButton));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", clickOnSubmit);
	}
}
































