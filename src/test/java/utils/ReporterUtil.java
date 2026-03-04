package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

/**
 * Class Name: ReporterUtil
 * Author: Nikitta Kuriakose
 * Description: Utility class for generating ExtentReports and attaching screenshots
 *              to test reports. Provides methods to initialize reports, capture screenshots,
 *              and attach them with descriptions and statuses.
 */
public class ReporterUtil extends Base {
    
    public static ExtentReports report;
    public static ExtentTest test;

    /**
     * Method Name: generateReports
     * Author: Nikitta Kuriakose
     * Description: Generates an ExtentReports instance with a Spark reporter.
     * Return Type: ExtentReports
     * Parameters:
     *   - String fileName: The name of the report file to be created
     */
    public static ExtentReports generateReports(String fileName) {
        File dir = new File("./reports/" + fileName + ".html");
        dir.getParentFile().mkdirs();

        report = new ExtentReports();
        ExtentSparkReporter spark = new ExtentSparkReporter(dir);
        report.attachReporter(spark);

        return report;
    }

    /**
     * Method Name: captureScreenshot
     * Author: Nikitta Kuriakose
     * Description: Captures a screenshot of the current browser window and saves it
     *              with a timestamped filename under the reports/screenshots directory.
     * Return Type: String
     * Parameters:
     *   - String fileName: The base name for the screenshot file
     */
    public static String captureScreenshot(String fileName) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String name = fileName + "_" + timestamp + ".png";

        String destPath = "./reports/screenshots/" + name;

        File destFile = new File(destPath);
        destFile.getParentFile().mkdirs();

        try {
            FileHandler.copy(src, destFile);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return destFile.getAbsolutePath();
    }

    /**
     * Method Name: attachScreenshot
     * Author: Nikitta Kuriakose
     * Description: Captures a screenshot and attaches it to the ExtentTest report
     *              with the given description and status.
     * Return Type: void
     * Parameters:
     *   - String fileName: The base name for the screenshot file
     *   - ExtentTest test: The ExtentTest instance to attach the screenshot to
     *   - String description: Description of the screenshot context
     *   - Status status: The status to log with the screenshot (INFO, PASS, FAIL, etc.)
     */
    public static void attachScreenshot(String fileName, ExtentTest test, String description, Status status) {
        try {
            String path = captureScreenshot(fileName);
            test.log(status, description,
                MediaEntityBuilder.createScreenCaptureFromPath(path).build());
        } catch (Exception e) {
            test.log(Status.FAIL, "Failed to attach screenshot: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Alternative attachScreenshot method (commented out)
    // public static void attachScreenshot(String fileName, ExtentTest test, String description) {
    //     try {
    //         String path = captureScreenshot(fileName);
    //         test.log(Status.INFO, description,
    //             MediaEntityBuilder.createScreenCaptureFromPath(path).build());
    //     } catch (Exception e) {
    //         e.printStackTrace();
    //     }
    // }
}