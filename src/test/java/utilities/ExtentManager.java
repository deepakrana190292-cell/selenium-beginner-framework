package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExtentManager {

	// keep instance private and provide synchronized access for thread-safety
	private static ExtentReports extent;

	public synchronized static ExtentReports getReportObject() {
		if (extent == null) {
			// Ensure reports directory exists
			String reportsDir = "reports";
			File dir = new File(reportsDir);
			try {
				if (!dir.exists()) {
					dir.mkdirs();
				}
			} catch (SecurityException se) {
				// if directory creation is restricted, fallback to current working directory
				reportsDir = ".";
				dir = new File(reportsDir);
			}

			// Add timestamp to report file name to avoid overwriting
			String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
			String path = reportsDir + File.separator + "index_" + timestamp + ".html";

			ExtentSparkReporter reporter = new ExtentSparkReporter(path);
			reporter.config().setReportName("Automation Report");
			reporter.config().setDocumentTitle("Automation Test Report");
			// set a readable timestamp format in the report
			reporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");

			extent = new ExtentReports();
			extent.attachReporter(reporter);
			extent.setSystemInfo("Environment", "QA");
			extent.setSystemInfo("User", System.getProperty("user.name"));
		}

		return extent;
	}

}
