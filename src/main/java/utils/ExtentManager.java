package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
	private static ExtentReports extent;
	
	public static ExtentReports getInstance()
	{
		if(extent == null)
		{
			ExtentSparkReporter spark = new ExtentSparkReporter("reports/extent-report.html");
			spark.config().setReportName("Parabank Automation Test Report");
			spark.config().setDocumentTitle("Parabank Test Results");
			
			extent = new ExtentReports();
			extent.attachReporter(spark);
		}
		return extent;
	}

}
