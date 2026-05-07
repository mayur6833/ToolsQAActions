package A_ElementsSection;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Ab_CheckBoxObjectClass
{
	private WebDriver driver;
	private WebDriverWait wait;
	
	public Ab_CheckBoxObjectClass(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	@FindBy(xpath = "//span[contains(text(),'Check Box')]")
	WebElement clickOnCheckboxSection;
	
	@FindBy(xpath = "//span[@aria-label='Select Home']")
	WebElement checkBoxClick;
	
	public void checkBoxLogic()
	{
		WebElement selectCheckBoxSection = wait.until(ExpectedConditions.visibilityOf(clickOnCheckboxSection));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", selectCheckBoxSection);
		
		WebElement selectCheckBox = wait.until(ExpectedConditions.visibilityOf(checkBoxClick));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", selectCheckBox);
		System.out.println("CheckBox selected  = "+selectCheckBox.isSelected());
	}
}
