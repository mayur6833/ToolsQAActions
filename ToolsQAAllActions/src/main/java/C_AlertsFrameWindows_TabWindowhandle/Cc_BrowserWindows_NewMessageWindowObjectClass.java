package C_AlertsFrameWindows_TabWindowhandle;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Cc_BrowserWindows_NewMessageWindowObjectClass
{
	private WebDriver driver;
	private WebDriverWait wait;
	
	public Cc_BrowserWindows_NewMessageWindowObjectClass(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	@FindBy(id = "messageWindowButton")
	WebElement clickOnNewWindowMessage;
	
	public void BrowserWindows_NewWindowMessage()
	{
		WebElement newMessageWindow = wait.until(ExpectedConditions.visibilityOf(clickOnNewWindowMessage));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", newMessageWindow);
		
		Set<String> allWindows = driver.getWindowHandles();
		Iterator<String> windows = allWindows.iterator();
		
		String mainWindow = windows.next();
		String newMessagedWindow = windows.next();
		
		driver.switchTo().window(newMessagedWindow);
		driver.switchTo().window(mainWindow);
	}
}
