package utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ScreenshotUtil {
	
	
	public static String captureScreenshot(WebDriver driver, String testName) {
		if (driver == null) {
			return null;
		}

		try {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File src = ts.getScreenshotAs(OutputType.FILE);

			Path screenshotsDir = Paths.get("screenshots");
			if (!Files.exists(screenshotsDir)) {
				Files.createDirectories(screenshotsDir);
			}

			String filename = testName + "_" + System.currentTimeMillis() + ".png";
			Path destPath = screenshotsDir.resolve(filename);

			FileUtils.copyFile(src, destPath.toFile());

			return destPath.toString();
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		} catch (ClassCastException e) {
			// Driver may not implement TakesScreenshot
			e.printStackTrace();
			return null;
		}
		
	}	

}