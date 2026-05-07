package A_ElementsSection;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Af_UplaodAndDowloadObjectClass 
{
	private WebDriver driver;
	private WebDriverWait wait;
	
	public Af_UplaodAndDowloadObjectClass(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	@FindBy(xpath = "//span[contains(text(),'Upload and Download')]")
	WebElement ElementUplaodAndDownload;
	
	@FindBy(id = "uploadFile")
	WebElement selectFile;
	
	public void uploadAndDownloadFileLogic()
	{
		WebElement clickOnElement = wait.until(ExpectedConditions.visibilityOf(ElementUplaodAndDownload));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", clickOnElement);
		
		//upload 
		try {
			WebElement chooseFile = wait.until(ExpectedConditions.visibilityOf(selectFile));
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", chooseFile);
			String FilePath = "C:\\Users\\Mahindarr\\Desktop\\Fresher Resume\\Mahendra_Yadav.pdf";
			chooseFile.sendKeys(FilePath);
			
		} catch (Exception e) {
			System.out.println("File Upload Failed !!!");
		}
		
		//Download
	}
}
