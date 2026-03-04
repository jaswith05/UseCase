package utils; 

import drivers.DriverManager; 
import org.openqa.selenium.OutputType; 
import org.openqa.selenium.TakesScreenshot; 
import org.apache.commons.io.FileUtils; 
import java.io.File; 
import java.io.IOException; 
import java.time.LocalDateTime; 
import java.time.format.DateTimeFormatter; 

public class ScreenshotUtil {

    public static String captureScreenshot(String testName) {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));

        String screenshotPath = "screenshots/" + testName + "_" + timestamp + ".png";

        try {
            TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();

            File sourceFile = ts.getScreenshotAs(OutputType.FILE);

            File destinationFile = new File(screenshotPath);

            destinationFile.getParentFile().mkdirs();

            FileUtils.copyFile(sourceFile, destinationFile);

            System.out.println("Screenshot saved at: " + screenshotPath);

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Failed to capture screenshot: " + e.getMessage());
        }

        return screenshotPath;
    }
}