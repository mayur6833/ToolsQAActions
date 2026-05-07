package A_ElementsSection;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Aa_TextBoxObjectClass 
{
	WebDriver driver;
	WebDriverWait wait;
	
	public Aa_TextBoxObjectClass(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	
	@FindBy(xpath = "//a[@href='/elements']//div[@class='card mt-4 top-card']")
	WebElement clickOnElement;
	
//	@FindBy(xpath = "//span[normalize-space()='Text Box']")
	@FindBy(xpath = "//span[contains(text(),'Text Box')]")
	WebElement clikconTextBox;
	
	@FindBy(id = "userName")
	WebElement FullName;
	
	@FindBy(id = "userEmail")
	WebElement Email;
	
	@FindBy(id = "currentAddress")
	WebElement CurrentAddress;
	
	@FindBy(id = "permanentAddress")
	WebElement PermanentAddress;
	
	@FindBy(id = "submit")
	WebElement submitBtn;
	
	@FindBy(id = "permanentAddress")
	WebElement savedInfo;
	
	public void clickOnElementsSection()
	{
		WebElement elementsSection = wait.until(ExpectedConditions.visibilityOf(clickOnElement));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", elementsSection);
	}
	
	public void textboxlogic(String Name, String mailID,String CA, String PA)
	{
		
		//clickOntextbox
		WebElement textboxSection = wait.until(ExpectedConditions.visibilityOf(clikconTextBox));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", textboxSection);
		
		//fullName
		wait.until(ExpectedConditions.visibilityOf(FullName)).sendKeys(Name);
		
		//Email
		wait.until(ExpectedConditions.visibilityOf(Email)).sendKeys(mailID);
		
		//Current Address
		wait.until(ExpectedConditions.visibilityOf(CurrentAddress)).sendKeys(CA);
		
		//Permanent Address
		wait.until(ExpectedConditions.visibilityOf(PermanentAddress)).sendKeys(PA);
		
		//Submit
		WebElement submitButton = wait.until(ExpectedConditions.visibilityOf(submitBtn));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", submitButton);
		
		//ForInfoChecking
		WebElement checkSavedInfo = wait.until(ExpectedConditions.visibilityOf(savedInfo));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", checkSavedInfo);
	}
}
