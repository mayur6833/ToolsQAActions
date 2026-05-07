package BaseClass;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseLogin 
{
	protected WebDriver driver;	
	@BeforeClass
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/");
	}
	
	@AfterMethod
	public void ifTestCaseFailed(ITestResult result) throws Exception
	{
		if(ITestResult.FAILURE == result.getStatus() && driver != null)
		{
			System.out.println(result.getName()+" testcase is Failed !!!");			
			
			String folderPath = System.getProperty("user.dir") + File.separator + "FailedTestScreenshots_DemoQAProject";
			File folder = new File(folderPath);
			if(!folder.exists())
			{
				folder.mkdirs();
				System.out.println("Screenshot folder created Successfully");
			}
			File TakeSS = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			String Time = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());
			String finalScreenshotFolder = folderPath + File.separator + result.getName() +  "_" + Time + ".png";
			File SavedSS = new File(finalScreenshotFolder);
			FileUtils.copyFile(TakeSS, SavedSS);
		}
	    else if(ITestResult.SKIP == result.getStatus())
	    {
	        // only runs when test is being retried — do nothing, just log
	        System.out.println(result.getName() + " is being retried, skipping screenshot...");
	    }
		else
		{
			System.out.println(result.getName()+" Testcase is Passed !!!");
		}
	}
	
	@AfterClass
	public void tearDown()
	{
		if(driver != null)
		{
			driver.quit();
		}
	}
}
