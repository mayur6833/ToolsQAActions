package D_AlertsFrameWindows_Alerts;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Da_AlertsActionsObjectClass 
{
	private WebDriver driver;
	private WebDriverWait wait;
	
	public Da_AlertsActionsObjectClass(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	@FindBy(xpath = "//span[contains(text(),'Alerts')]")
	WebElement clickOnAlertsSection;
	
	public void clickOnAlertFrameANDWindow_Alerts()
	{
		WebElement clickOnAlert = wait.until(ExpectedConditions.visibilityOf(clickOnAlertsSection));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", clickOnAlert);
	}
	
	@FindBy(id = "alertButton")
	WebElement normalAlertButton;
	
	public void A_normalAlert()
	{
		WebElement normalA = wait.until(ExpectedConditions.visibilityOf(normalAlertButton));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", normalA);
		Alert alert = driver.switchTo().alert();
		alert.accept();
	}
	
	@FindBy(id = "timerAlertButton")
	WebElement timeAlert;
	
	public void B_timerAlert()
	{
		WebElement timerA = wait.until(ExpectedConditions.visibilityOf(timeAlert));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", timerA);
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
	}
	
	@FindBy(id = "confirmButton")
	WebElement confirmAlert;
	
	public void C_confirmAlert() 
	{
		WebElement confirmA = wait.until(ExpectedConditions.visibilityOf(confirmAlert));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", confirmA);
		Alert alert = driver.switchTo().alert();
		alert.dismiss();
		//Thread.sleep(5000);
	}
	
	@FindBy(id = "promtButton")
	WebElement promptAlert;
	
	public void D_promptAlert()
	{
		WebElement promptA = wait.until(ExpectedConditions.visibilityOf(promptAlert));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", promptA);
		Alert alert = driver.switchTo().alert();
		alert.sendKeys("Prompt Alert display");
		//Thread.sleep(5000);
		alert.accept();
		//Thread.sleep(5000);
	}
}
