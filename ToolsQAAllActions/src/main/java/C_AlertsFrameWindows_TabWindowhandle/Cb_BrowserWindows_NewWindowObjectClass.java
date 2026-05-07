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

public class Cb_BrowserWindows_NewWindowObjectClass 
{
	private WebDriver driver;
	private WebDriverWait wait;
	
	public Cb_BrowserWindows_NewWindowObjectClass(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	@FindBy(id = "windowButton")
	WebElement clickOnNewWindow;
	
	public void BrowserWindows_NewWindow()
	{
		WebElement newWindow = wait.until(ExpectedConditions.visibilityOf(clickOnNewWindow));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", newWindow);
		
		Set<String> allWindows = driver.getWindowHandles();
		Iterator<String> windows = allWindows.iterator();
		
		String mainWidow = windows.next();
		String newOpenedWindow = windows.next();
		
		driver.switchTo().window(newOpenedWindow);
		driver.get("https://www.flipkart.com");
		//Do All Actions on Newly opened Window
		
		// And the switch back to main window
		driver.switchTo().window(mainWidow);
		//Continue on main Window
	}
}
