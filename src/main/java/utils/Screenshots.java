package utils;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshots {
	
	public static String captureScreenshot(WebDriver driver, String screenshotName) {
		try {
			
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			
			String path = System.getProperty("user.dir")+ "/screenshots/"+screenshotName+".png";
			System.out.println("Path for screenshot is: "+path);
			FileUtils.copyFile(src, new File(path));
			
			return path;
			
		}
		catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
}
