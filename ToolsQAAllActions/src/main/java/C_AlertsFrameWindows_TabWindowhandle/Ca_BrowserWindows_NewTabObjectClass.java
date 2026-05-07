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

public class Ca_BrowserWindows_NewTabObjectClass 
{
	private WebDriver driver;
	private WebDriverWait wait;
	
	public Ca_BrowserWindows_NewTabObjectClass(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	@FindBy(xpath = "//h5[normalize-space()='Alerts, Frame & Windows']")
	WebElement AlertFrameANDWindowSection;
	
	public void clickOnAlertFrameANDWindows()
	{
		WebElement AlertFrameANDWindowSectionClick = wait.until(ExpectedConditions.visibilityOf(AlertFrameANDWindowSection));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", AlertFrameANDWindowSectionClick);
	}
	
	
	@FindBy(xpath = "//span[contains(text(),'Browser Windows')]")
	WebElement BrowserWindowSection;
	
	public void clickOnAlertFrameANDWindow_BrowserAndWindows()
	{	
		WebElement BrowserWindowSectionClick = wait.until(ExpectedConditions.visibilityOf(BrowserWindowSection));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", BrowserWindowSectionClick);
	}
	
	
	@FindBy(id = "tabButton")
	WebElement clickOnNewTab;
	
	public void BrowserWindows_NewTab()
	{
		WebElement newTab = wait.until(ExpectedConditions.visibilityOf(clickOnNewTab));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", newTab);
		
		Set<String> allTabs = driver.getWindowHandles();
		Iterator<String> tabs = allTabs.iterator();
		
		String mainTab = tabs.next();
		String newOpendTab = tabs.next();
		
		driver.switchTo().window(newOpendTab);
		driver.get("https://www.flipkart.com");	
		//Do all Actions on newly Open Tabs 
		
		//Then switch back to main Tab
		driver.switchTo().window(mainTab);
		//Continue on Main Tab
	}
}
