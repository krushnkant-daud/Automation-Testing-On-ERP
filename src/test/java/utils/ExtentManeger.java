package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManeger {
	
	private static ExtentReports extent;

	public static ExtentReports getReportInstance() {
		if (extent == null) {
			ExtentSparkReporter reporter = new ExtentSparkReporter("./test-output/ExtentReport.html");
			reporter.config().setReportName("Testing_ERP");
			reporter.config().setDocumentTitle("Test Execution Report");

			extent = new ExtentReports();
			extent.attachReporter(reporter);
			extent.setSystemInfo("Tester", "Krushnakant Daud");
		}
		return extent;
	}


}
