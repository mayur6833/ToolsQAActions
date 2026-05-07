package A_ElementsSection;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Ac_RadioButtonObjectClass 
{
	private WebDriver driver;
	private WebDriverWait wait;
	
	public Ac_RadioButtonObjectClass(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	@FindBy(xpath = "//span[contains(text(),'Radio Button')]")
	WebElement SelectElement_RadioButton;
	
	@FindBy(id = "impressiveRadio")
	WebElement radiobutton;
	
	public void radiobuttonLogic()
	{
		WebElement clickOnRadioButtonElement = wait.until(ExpectedConditions.visibilityOf(SelectElement_RadioButton));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", clickOnRadioButtonElement);
		
		WebElement selectRadioButton = wait.until(ExpectedConditions.visibilityOf(radiobutton));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", selectRadioButton);
		System.out.println("RadioButton Selected = "+selectRadioButton.isSelected());
	}
}
