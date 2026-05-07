package A_ElementsSection;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Ae_ButtonsObjectClass 
{
	private WebDriver driver;
	private WebDriverWait wait;
	
	public Ae_ButtonsObjectClass(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	@FindBy(xpath = "//span[contains(text(),'Buttons')]")
	WebElement clickOnElement_Buttons;
	
	@FindBy(id = "doubleClickBtn")
	WebElement doubleClickBtn;
	
	@FindBy(id = "rightClickBtn")
	WebElement rightClickBtn;
	
	@FindBy(xpath = "//button[text()='Click Me']")
	WebElement normalClickBtn;
	
	public void buttonsLogic()
	{
		Actions act = new Actions(driver);
		
		WebElement clickOnButtons = wait.until(ExpectedConditions.visibilityOf(clickOnElement_Buttons));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", clickOnButtons);
		
		WebElement doubleClick = wait.until(ExpectedConditions.elementToBeClickable(doubleClickBtn));
//		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", doubleClick);
		act.doubleClick(doubleClick).perform();
		
		WebElement rightClick = wait.until(ExpectedConditions.elementToBeClickable(rightClickBtn));
//		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", rightClick);
		act.contextClick(rightClick).perform();
		
		WebElement normalClick = wait.until(ExpectedConditions.elementToBeClickable(normalClickBtn));
//		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", click);
		normalClick.click();
	}
}



































