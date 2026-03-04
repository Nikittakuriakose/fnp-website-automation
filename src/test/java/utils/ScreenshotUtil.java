package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

/**
 * Class Name: ScreenshotUtil
 * Author: Nikitta Kuriakose
 * Description: Utility class for capturing screenshots during test execution.
 *              Saves screenshots with timestamped filenames under the screenshots directory.
 */
public class ScreenshotUtil extends Base {
    
    /**
     * Method Name: takeScreenshot
     * Author: Nikitta Kuriakose
     * Description: Captures a screenshot of the current browser window and saves it
     *              with a timestamped filename in the screenshots folder.
     * Return Type: void
     * Parameters:
     *   - String fileName: The base name for the screenshot file
     */
    public static void takeScreenshot(String fileName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            File dir = new File("./screenshots/" + fileName + timestamp + ".png");

            dir.getParentFile().mkdirs();
            FileHandler.copy(src, dir);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}