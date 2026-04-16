package utils;

import java.io.File;
import java.nio.file.Files;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {
	
	public static String captureScreenshot(WebDriver driver, String testName)
	{
		try {
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String path = "reports/"+testName+".png";
			
			Files.copy(src.toPath(), new File(path).toPath());
			
			return path;
		}catch (Exception e) {
			return null;
		}
		
	}

}
