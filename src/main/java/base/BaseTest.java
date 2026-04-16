package base;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utils.ConfigReader;
import utils.DriverFactory;
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class BaseTest{
	
	protected WebDriver driver;
	protected ExtentReports extent;
	protected ExtentTest test;
	
	@BeforeMethod
	public void setup(Method method)
	{
		driver = DriverFactory.init();
		driver.get(ConfigReader.get("url"));
		
		extent = ExtentManager.getInstance();
		test = extent.createTest(method.getName());
	}
	
	@AfterMethod
	public void tearDown(ITestResult result)
	{
		if(result.getStatus() == ITestResult.FAILURE)
		{
			String path = ScreenshotUtil.captureScreenshot(driver, result.getName());
			test.fail("Test Failed");
			if (path != null && !path.trim().isEmpty()) {
				test.addScreenCaptureFromPath(path);
			} else {
				test.info("Screenshot could not be captured.");
			}
		}
		driver.quit();
		extent.flush();
	}
}